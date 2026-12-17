package com.facerecognitionsdk
import android.content.ContentResolver
import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.util.Log
import com.facebook.react.bridge.*
import com.facebook.react.bridge.ReactApplicationContext
import com.facebook.react.bridge.ReactContextBaseJavaModule
import com.facebook.react.bridge.ReactMethod
import com.kbyai.facesdk.FaceBox
import com.kbyai.facesdk.FaceDetectionParam
import com.kbyai.facesdk.FaceSDK
import java.io.ByteArrayOutputStream
import com.facebook.react.bridge.Arguments
import com.facebook.react.bridge.WritableArray
import com.facerecognitionsdk.Utils
import android.util.Base64
import com.facebook.react.modules.core.DeviceEventManagerModule
import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors

class FaceSDKModule(reactContext: ReactApplicationContext) : ReactContextBaseJavaModule(reactContext) {

  private var checkLivenessLevel: Int = 0
  private var listenerCount = 0

  private val faceGallery = FaceGallery()

  // One worker keeps gallery operations in call order (a load always completes before a
  // later search) and keeps 1:N comparisons off the React Native module thread.
  private val galleryExecutor: ExecutorService = Executors.newSingleThreadExecutor { runnable ->
    Thread(runnable, "FaceGallery").apply { isDaemon = true }
  }

  companion object {
    public var faceRecognitionSdkViewManager: FaceRecognitionSdkViewManager? = null
    private const val DEFAULT_DUPLICATE_THRESHOLD = 0.8f
  }

  override fun getName() = "FaceSDKModule"

  override fun initialize() {
    super.initialize()
  }

  private fun sendEvent(reactContext: ReactApplicationContext, eventName: String, params: WritableArray?) {
    reactContext
      .getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter::class.java)
      .emit(eventName, params)
  }

  @ReactMethod
  fun setActivation(license: String, promise: Promise){
    val ret = FaceSDK.setActivation(license)

    promise.resolve(ret)
  }

  @ReactMethod
  fun initSDK(promise: Promise){
    Log.d("FaceSDKModule", "initSDK")
    val reactContext: ReactApplicationContext = getReactApplicationContext()
    val context: Context = reactContext.getApplicationContext()
    val ret = FaceSDK.init(context.assets)
    promise.resolve(ret)
  }

  @ReactMethod
  fun setParam(checkLivenessLevel: Int, promise: Promise){
    Log.d("FaceSDKModule", "setParam")
    this.checkLivenessLevel = checkLivenessLevel
    promise.resolve(0)
  }

  @ReactMethod
  fun extractFaces(imagePath: String, promise: Promise){
    Log.d("FaceSDKModule", "extractFaces")
    val imageUri = Uri.parse(imagePath)
    val reactContext: ReactApplicationContext = getReactApplicationContext()
    val context: Context = reactContext.getApplicationContext()
    val faceBoxesMap: WritableArray = Arguments.createArray()

    val bitmap: Bitmap? = Utils.getCorrectlyOrientedImage(context, imageUri)
    if(bitmap != null) {
      val param = FaceDetectionParam()
      param.check_liveness = true
      param.check_liveness_level = checkLivenessLevel

      var faceBoxes: List<FaceBox>? = FaceSDK.faceDetection(bitmap, param)
      if (!faceBoxes.isNullOrEmpty()) {
        for (face in faceBoxes!!) {
          val faceImage = Utils.cropFace(bitmap, face)
          val templates = FaceSDK.templateExtraction(bitmap, face)

          val byteArrayOutputStream = ByteArrayOutputStream()
          faceImage.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream)
          val faceJpg: ByteArray = byteArrayOutputStream.toByteArray()

          val e: WritableMap = Arguments.createMap()
          e.putString("x1", face.x1.toString())
          e.putString("y1", face.y1.toString())
          e.putString("x2", face.x2.toString())
          e.putString("y2", face.y2.toString())
          e.putString("liveness", face.liveness.toString())
          e.putString("yaw", face.yaw.toString())
          e.putString("roll", face.roll.toString())
          e.putString("pitch", face.pitch.toString())
          e.putString("templates", Utils.byteArrayToBase64(templates))
          e.putString("faceJpg", Utils.byteArrayToBase64(faceJpg))
          e.putString("frameWidth", bitmap.width.toString())
          e.putString("frameHeight", bitmap.height.toString())
          faceBoxesMap.pushMap(e)
        }
      }
    }

    promise.resolve(faceBoxesMap)
  }

  @ReactMethod
  fun similarityCalculation(templates1: String, templates2: String, promise: Promise) {
    val similarity = FaceSDK.similarityCalculation(Utils.base64ToByteArray(templates1), Utils.base64ToByteArray(templates2))
    Log.e("KBY", "similarityCalculation" + similarity)
    promise.resolve(similarity)
  }

  @ReactMethod
  fun startCamera(promise: Promise) {
    Log.e("KBY", "start camera" + faceRecognitionSdkViewManager);
    faceRecognitionSdkViewManager?.startCamera()
    promise.resolve(0)
  }

  @ReactMethod
  fun stopCamera(promise: Promise) {
    Log.e("KBY", "stop camera");
    faceRecognitionSdkViewManager?.stopCamera()
    promise.resolve(0)
  }

  /**
   * Replaces the duplicate-check gallery.
   * persons: [{ id: string | number, templates: string | string[] }, ...]
   * Several entries may share an ID (e.g. one SQLite row per template); they are merged.
   */
  @ReactMethod
  fun loadFaceGallery(persons: ReadableArray, promise: Promise) {
    val entries = try {
      (0 until persons.size()).map { index ->
        if (persons.getType(index) != ReadableType.Map) {
          throw FaceGallery.InvalidTemplateException("Gallery entry $index must be an object { id, templates }")
        }
        val person = persons.getMap(index)!!
        val id = readId(person, index)
        id to readTemplates(person.getDynamic("templates"), id)
      }
    } catch (e: Exception) {
      rejectGallery(promise, e)
      return
    }

    runOnGallery(promise) {
      faceGallery.replace(entries)
      galleryInfo()
    }
  }

  /** Appends templates (string | string[]) to one person, e.g. right after a registration is saved. */
  @ReactMethod
  fun addToFaceGallery(id: Dynamic, templates: Dynamic, promise: Promise) {
    val (personId, list) = try {
      val personId = readId(id)
      personId to readTemplates(templates, personId)
    } catch (e: Exception) {
      rejectGallery(promise, e)
      return
    }

    runOnGallery(promise) {
      faceGallery.add(personId, list)
      galleryInfo()
    }
  }

  @ReactMethod
  fun removeFromFaceGallery(id: Dynamic, promise: Promise) {
    val personId = try {
      readId(id)
    } catch (e: Exception) {
      rejectGallery(promise, e)
      return
    }

    runOnGallery(promise) { faceGallery.remove(personId) }
  }

  @ReactMethod
  fun clearFaceGallery(promise: Promise) {
    runOnGallery(promise) {
      faceGallery.clear()
      galleryInfo()
    }
  }

  @ReactMethod
  fun getFaceGalleryInfo(promise: Promise) {
    runOnGallery(promise) { galleryInfo() }
  }

  /**
   * Compares one face template with every template in the gallery.
   * options: { threshold?: number (default 0.8), excludeIds?: (string | number)[], maxResults?: number (0 = all) }
   * Resolves to [{ id, score, matchedTemplates, totalTemplates }] sorted by score, or [] if no duplicate.
   */
  @ReactMethod
  fun findDuplicateFaces(template: String, options: ReadableMap?, promise: Promise) {
    val search = try {
      readDuplicateSearchOptions(options)
    } catch (e: Exception) {
      rejectGallery(promise, e)
      return
    }

    runOnGallery(promise) {
      val probe = faceGallery.decodeProbe(template)
      val result = Arguments.createArray()
      for (match in faceGallery.search(probe, search.threshold, search.excludeIds, search.maxResults)) {
        val item = Arguments.createMap()
        item.putString("id", match.id)
        item.putDouble("score", match.score.toDouble())
        item.putInt("matchedTemplates", match.matchedTemplates)
        item.putInt("totalTemplates", match.totalTemplates)
        result.pushMap(item)
      }
      result
    }
  }

  private fun runOnGallery(promise: Promise, block: () -> Any?) {
    galleryExecutor.execute {
      try {
        promise.resolve(block())
      } catch (e: Exception) {
        rejectGallery(promise, e)
      }
    }
  }

  private fun rejectGallery(promise: Promise, e: Exception) {
    if (e is FaceGallery.InvalidTemplateException) {
      promise.reject("E_INVALID_TEMPLATE", e.message, e)
    } else {
      Log.e("FaceSDKModule", "Face gallery operation failed", e)
      promise.reject("E_FACE_GALLERY", e.message ?: e.toString(), e)
    }
  }

  private fun galleryInfo(): WritableMap {
    val info = Arguments.createMap()
    info.putInt("persons", faceGallery.personCount)
    info.putInt("templates", faceGallery.templateCount)
    return info
  }

  private fun readId(person: ReadableMap, index: Int): String {
    val id = when (if (person.hasKey("id")) person.getType("id") else ReadableType.Null) {
      ReadableType.String -> person.getString("id")!!.trim()
      ReadableType.Number -> numberToId(person.getDouble("id"))
      else -> ""
    }
    if (id.isEmpty()) throw FaceGallery.InvalidTemplateException("Gallery entry $index has no id")
    return id
  }

  private fun readId(value: Dynamic): String {
    val id = when (value.type) {
      ReadableType.String -> (value.asString() ?: "").trim()
      ReadableType.Number -> numberToId(value.asDouble())
      else -> ""
    }
    if (id.isEmpty()) throw FaceGallery.InvalidTemplateException("ID must be a non-empty string or a number")
    return id
  }

  private class DuplicateSearchOptions(val threshold: Float, val excludeIds: Set<String>, val maxResults: Int)

  private fun readDuplicateSearchOptions(options: ReadableMap?): DuplicateSearchOptions {
    val threshold = if (hasOption(options, "threshold")) {
      options!!.getDouble("threshold").toFloat()
    } else {
      DEFAULT_DUPLICATE_THRESHOLD
    }
    val maxResults = if (hasOption(options, "maxResults")) options!!.getInt("maxResults") else 0
    val excludeIds = HashSet<String>()
    if (hasOption(options, "excludeIds")) {
      val ids = options!!.getArray("excludeIds")!!
      for (i in 0 until ids.size()) {
        when (ids.getType(i)) {
          ReadableType.String -> excludeIds.add((ids.getString(i) ?: "").trim())
          ReadableType.Number -> excludeIds.add(numberToId(ids.getDouble(i)))
          else -> Unit
        }
      }
    }
    return DuplicateSearchOptions(threshold, excludeIds, maxResults)
  }

  private fun hasOption(options: ReadableMap?, key: String): Boolean =
    options != null && options.hasKey(key) && !options.isNull(key)

  private fun readTemplates(value: Dynamic?, id: String): List<String> {
    if (value != null && value.type == ReadableType.String) return listOf(value.asString() ?: "")
    if (value != null && value.type == ReadableType.Array) {
      val array = value.asArray()!!
      return (0 until array.size()).map { i ->
        if (array.getType(i) != ReadableType.String) {
          throw FaceGallery.InvalidTemplateException("Face template $i of ID '$id' must be a Base64 string")
        }
        array.getString(i) ?: ""
      }
    }
    throw FaceGallery.InvalidTemplateException(
      "templates of ID '$id' must be a Base64 string or an array of Base64 strings"
    )
  }

  // JS numbers arrive as doubles; keep integral IDs as "123", not "123.0", so they match string IDs.
  private fun numberToId(value: Double): String =
    if (value % 1.0 == 0.0) value.toLong().toString() else value.toString()
}
