package com.facerecognitionsdk

import com.kbyai.facesdk.FaceSDK

/**
 * In-memory 1:N gallery of registered face templates, used for duplicate-face checks.
 *
 * Each person (employee/staff ID) may own several templates. Readers always work on an
 * immutable snapshot, so a search never observes a half-applied load/add/remove.
 */
class FaceGallery {

  class InvalidTemplateException(message: String) : IllegalArgumentException(message)

  data class Match(
    val id: String,
    val score: Float,
    val matchedTemplates: Int,
    val totalTemplates: Int
  )

  private class Snapshot(
    val persons: Map<String, List<ByteArray>>,
    val templateSize: Int
  ) {
    val templateCount: Int = persons.values.sumOf { it.size }
  }

  @Volatile
  private var snapshot = Snapshot(emptyMap(), 0)
  private val writeLock = Any()

  val personCount: Int get() = snapshot.persons.size
  val templateCount: Int get() = snapshot.templateCount

  /** Replaces the whole gallery. Entries that share an ID are merged. Nothing changes on error. */
  fun replace(entries: List<Pair<String, List<String>>>) {
    synchronized(writeLock) {
      snapshot = build(LinkedHashMap(), 0, entries)
    }
  }

  /** Appends templates to a person, creating the person if needed. Nothing changes on error. */
  fun add(id: String, templates: List<String>) {
    synchronized(writeLock) {
      val current = snapshot
      val persons = LinkedHashMap<String, MutableList<ByteArray>>()
      current.persons.forEach { (key, value) -> persons[key] = value.toMutableList() }
      snapshot = build(persons, current.templateSize, listOf(id to templates))
    }
  }

  fun remove(id: String): Boolean {
    synchronized(writeLock) {
      val current = snapshot
      if (!current.persons.containsKey(id)) return false
      val persons = LinkedHashMap(current.persons)
      persons.remove(id)
      snapshot = Snapshot(persons, if (persons.isEmpty()) 0 else current.templateSize)
      return true
    }
  }

  fun clear() {
    synchronized(writeLock) {
      snapshot = Snapshot(emptyMap(), 0)
    }
  }

  /**
   * Compares [probe] with every template of every person (except [excludeIds]) and returns
   * the persons with at least one template scoring >= [threshold], best score first.
   */
  fun search(probe: ByteArray, threshold: Float, excludeIds: Set<String>, maxResults: Int): List<Match> {
    val current = snapshot
    if (current.templateSize != 0 && probe.size != current.templateSize) {
      throw InvalidTemplateException(
        "Face template has ${probe.size} bytes, but registered templates have ${current.templateSize} bytes"
      )
    }

    val matches = ArrayList<Match>()
    for ((id, templates) in current.persons) {
      if (id in excludeIds) continue
      var best = -1f
      var matched = 0
      for (template in templates) {
        val score = FaceSDK.similarityCalculation(probe, template)
        if (score > best) best = score
        if (score >= threshold) matched++
      }
      if (matched > 0) matches.add(Match(id, best, matched, templates.size))
    }

    matches.sortByDescending { it.score }
    return if (maxResults > 0 && matches.size > maxResults) matches.subList(0, maxResults) else matches
  }

  fun decodeProbe(base64: String): ByteArray =
    decode(base64) ?: throw InvalidTemplateException("Face template is empty or not valid Base64")

  private fun build(
    persons: LinkedHashMap<String, MutableList<ByteArray>>,
    initialTemplateSize: Int,
    entries: List<Pair<String, List<String>>>
  ): Snapshot {
    // The native comparison assumes equally sized templates; a size mismatch means a corrupt
    // row or a template produced by an incompatible SDK version, so reject it rather than compare.
    var templateSize = initialTemplateSize
    for ((id, templates) in entries) {
      if (id.isBlank()) throw InvalidTemplateException("Person ID must not be empty")
      templates.forEachIndexed { index, base64 ->
        val bytes = decode(base64)
          ?: throw InvalidTemplateException("Face template $index of ID '$id' is empty or not valid Base64")
        if (templateSize == 0) {
          templateSize = bytes.size
        } else if (bytes.size != templateSize) {
          throw InvalidTemplateException(
            "Face template $index of ID '$id' has ${bytes.size} bytes, expected $templateSize bytes"
          )
        }
        persons.getOrPut(id) { mutableListOf() }.add(bytes)
      }
    }
    return Snapshot(persons, templateSize)
  }

  private fun decode(base64: String): ByteArray? =
    try {
      Utils.base64ToByteArray(base64.trim()).takeIf { it.isNotEmpty() }
    } catch (e: IllegalArgumentException) {
      null
    }
}
