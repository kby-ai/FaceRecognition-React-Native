<p align="center">
  <a href="https://play.google.com/store/apps/dev?id=7086930298279250852" target="_blank">
    <img alt="" src="https://github-production-user-asset-6210df.s3.amazonaws.com/125717930/246971879-8ce757c3-90dc-438d-807f-3f3d29ddc064.png" width=500/>
  </a>  
</p>

### Our facial recognition algorithm is globally top-ranked by NIST in the FRVT 1:1 leaderboards. <span><img src="https://github.com/kby-ai/.github/assets/125717930/bcf351c5-8b7a-496e-a8f9-c236eb8ad59e" alt="badge" width="36" height="20"></span>  
[Latest NIST FRVT evaluation report 2024-12-20](https://pages.nist.gov/frvt/html/frvt11.html)  

![FRVT Sheet](https://github.com/user-attachments/assets/16b4cee2-3a91-453f-94e0-9e81262393d7)

#### 🆔 ID Document Liveness Detection - Linux - [Here](https://web.kby-ai.com)  <span><img src="https://github.com/kby-ai/.github/assets/125717930/bcf351c5-8b7a-496e-a8f9-c236eb8ad59e" alt="badge" width="36" height="20"></span>
#### 🤗 Hugging Face - [Here](https://huggingface.co/kby-ai)
#### 📚 Product & Resources - [Here](https://github.com/kby-ai/Product)
#### 🛟 Help Center - [Here](https://docs.kby-ai.com)
#### 💼 KYC Verification Demo - [Here](https://github.com/kby-ai/KYC-Verification-Demo-Android)
#### 🙋‍♀️ Docker Hub - [Here](https://hub.docker.com/u/kbyai)

# FaceRecognition-React-Native

## Overview

This repository demonstrates both `face liveness detection` and `face recognition` technology for `React-Native` on `Android` and `iOS` platforms.

On `Android`, it also supports a native **duplicate face check (1:N)**: when you register a new person, the SDK compares the new face with every registered face, so the same face can't be registered under a second ID (for example, two employee IDs). See [2.3 Duplicate Face Check](#23-duplicate-face-check-1n).

> In this repository, we integrated `KBY-AI`'s `face liveness detection` and `face recognition` technology into the `React-Native` project for both `Android` and `iOS`.</br>
### ◾FaceSDK(Mobile) Details

  | Basic      | 🔽 Standard | Premium |
  |------------------|------------------|------------------|
  | Face Detection        | <b>Face Detection</b>    | Face Detection |
  | Face Liveness Detection        | <b>Face Liveness Detection</b>    | Face Liveness Detection |
  | Pose Estimation        | <b>Pose Estimation</b>    | Pose Estimation |
  |         | <b>Face Recognition</b>    | Face Recognition |
  |         |         | 68 points Face Landmark Detection |
  |         |         | Face Quality Calculation |
  |         |         | Face Occlusion Detection |
  |         |         | Eye Closure Detection |
  |         |         | Age, Gender Estimation |

### ◾FaceSDK(Mobile) Product List
  | No.      | Repository | SDK Details |
  |------------------|------------------|------------------|
  | 1        | [Face Liveness Detection - Android](https://github.com/kby-ai/FaceLivenessDetection-Android)    | Basic SDK |
  | 2        | [Face Liveness Detection - iOS](https://github.com/kby-ai/FaceLivenessDetection-iOS)    | Basic SDK |
  | 3        | [Face Recognition + Face Liveness Detection - Android](https://github.com/kby-ai/FaceRecognition-Android)    | Standard SDK |
  | 4        | [Face Recognition + Face Liveness Detection - iOS](https://github.com/kby-ai/FaceRecognition-iOS)    | Standard SDK |
  | 5        | [Face Recognition + Face Liveness Detection - Flutter](https://github.com/kby-ai/FaceRecognition-Flutter)        | Standard SDK |
  | 6        | [Face Recognition + Face Liveness Detection - Ionic-Cordova](https://github.com/kby-ai/FaceRecognition-Ionic-Cordova)        | Standard SDK |
  | ➡️        | <b>[Face Recognition + Face Liveness Detection - React-Native](https://github.com/kby-ai/FaceRecognition-React-Native)</b>        | <b>Standard SDK</b> |
  | 8        | [Face Attribute - Android](https://github.com/kby-ai/FaceAttribute-Android)        | Premium SDK |
  | 9        | [Face Attribute - iOS](https://github.com/kby-ai/FaceAttribute-iOS)        | Premium SDK |
  | 10        | [Face Attribute - Flutter](https://github.com/kby-ai/FaceAttribute-Flutter)        | Premium SDK |

 > To get `Face SDK(server)`, please visit products [here](https://github.com/kby-ai/Product).<br/>

## Try with Demo App

### Google Play

<a href="https://play.google.com/store/apps/details?id=com.kbyai.facerecognition" target="_blank">
  <img alt="" src="https://user-images.githubusercontent.com/125717930/230804673-17c99e7d-6a21-4a64-8b9e-a465142da148.png" height=80/>
</a>

### App Store

<a href="https://apps.apple.com/us/app/kby-ai-face-recognition/id6448648922" target="_blank">
  <img alt="" src="https://user-images.githubusercontent.com/125717930/235276083-d20fe057-214d-497c-a431-4569bbeed2fe.png" height=80/>
</a>

## Performance Video

You can visit our YouTube video [here](https://www.youtube.com/watch?v=HpDggnWsG1c) to see how well our demo app works.</br></br>
[![Face Recognition Android](https://img.youtube.com/vi/HpDggnWsG1c/0.jpg)](https://www.youtube.com/watch?v=HpDggnWsG1c)


## Screenshots

<p float="left">
  <img src="https://github.com/kby-ai/FaceRecognition-Flutter/assets/125717930/724fa0e5-7d32-45f4-9d63-c192e79c15a0" width=200/>
  <img src="https://github.com/kby-ai/FaceRecognition-Flutter/assets/125717930/ea7f4653-10dc-45d4-a00c-2ae65cfd678b" width=200/>
  <img src="https://github.com/kby-ai/FaceRecognition-Flutter/assets/125717930/f1b0a0cd-5e5d-4b03-9dae-a1d3839eb8ee" width=200/>
</p>

<p float="left">
  
  <img src="https://github.com/kby-ai/FaceRecognition-Flutter/assets/125717930/cd8d4643-cbca-4fc5-b239-574383bbdc88" width=200/>
  <img src="https://github.com/kby-ai/FaceRecognition-Flutter/assets/125717930/763dd8fa-2463-4534-9497-370b4a9dfd62" width=200/>
  <img src="https://github.com/kby-ai/FaceRecognition-Flutter/assets/125717930/26f1c3aa-d90a-4935-af8a-bff6741bbefc" width=200/>
</p>

## SDK License

The face recognition project relies on `KBY-AI`'s SDK, which requires a license for each `application ID`.

- The code below shows how to use the license: https://github.com/kby-ai/FaceRecognition-React-Native/blob/170b598257d015302ac87106d9022bbab8831248/example/src/MainPage.tsx#L17-L34

- To request a license, please contact us:</br>
🧙`Email:` contact@kby-ai.com</br>
🧙`Telegram:` [@kbyaisupport](https://t.me/kbyaisupport)</br>
🧙`WhatsApp:` [+13348402323](https://wa.me/+13348402323)</br>
🧙`Discord:` [KBY-AI](https://discord.gg/6wm383re2s)</br>
🧙`Teams:` [KBY-AI](https://teams.live.com/l/invite/FBAYGB1-IlXkuQM3AY)</br>

## How To Run
### 1. Setting Up React-Native Development Environment
  Make sure you have `React-Native` installed.</br> 
  If you don't have `React-Native` installed, please follow the instructions provided in the official `React-Native` documentation [here](https://reactnative.dev/docs/environment-setup).</br>
### 2. Running the Android App
  Run the following commands:
  ```bash
  yarn
  cd example
  yarn
  yarn android
  ```
  Or you can run build by `npm` instead of `yarn` as follows:
  ```bash
  npm i
  cd example
  npm i
  npx react-native run-android
  ```
### 3. Running the iOS App
  Run the following commands:
  ```bash
  yarn
  cd example
  yarn
  cd ios
  pod install
  cd ..
  yarn ios
  ```
  Please open the `FaceRecognitionSdkExample.xcworkspace` in `Xcode` and run the app.
  Or you can build project by `npm` instead of `yarn` as follows:
  ```bash
  npm i
  cd example
  npm i
  cd ios
  pod install
  cd ..
  npx react-native run-ios
  ```
## About SDK
### 1. Setup
### 1.1 Setting Up Face SDK
  > Android

  -  Copy the SDK (folder: `libfacesdk`) to the folder `android` in your project path.</br>
  -  Add the SDK to the project in `settings.gradle`
  ```java
  include ':libfacesdk'
  ```
### 2 API Usages
#### 2.1 FaceSDKModule
  - Activate the `FaceSDKModule` by calling the `setActivation` method:
  ```kotlin
        var ret = await FaceSDKModule.setActivation("...");
        console.log("set activation:", ret);
  ```
  - Initialize the `FaceSDKModule` by calling the `initSDK` method:
  ```kotlin
      var ret = await FaceSDKModule.initSDK();
  ```
  - Set parameters using the  `setParam` method:
  ```kotlin
    var ret = await FaceSDKModule.setParam(checkLivenessLevel);
  ```
  - Extract faces using the `extractFaces` method:
  ```kotlin
    var faceBoxes = await FaceSDKModule.extractFaces(uri);
  ```
  - Calculate the similarity between faces using the `similarityCalculation` method:
  ```kotlin
    const similarity = await FaceSDKModule.similarityCalculation(
        face.templates,
        person.templates
    );
  ```
#### 2.2 FaceRecognitionSdkView
  - To build the native camera screen and process face detection, please refer to the [example/src/FaceRecognitionPage.tsx](https://github.com/kby-ai/FaceRecognition-React-Native/blob/main/example/src/FaceRecognitionPage.tsx) file in the repository. 
  
```tsx
  <FaceRecognitionSdkView style={styles.box} livenessLevel={1} cameraLens={1} />
```
 - To obtain the face detection results, use the following code:
```tsx
      const eventEmitter = new NativeEventEmitter(FaceSDKModule);
      let eventListener = eventEmitter.addListener('onFaceDetected', (event) => {
          setFaces(event);
          if (recognized == false) {
              identifyPerson(event);
          }
      });
```
  - To start and stop the camera, use the following code:
```tsx
    //Start Camera
    const startCamera = async () => {
        await FaceSDKModule.startCamera();
    }

    //Stop Camera
    const stopCamera = async () => {
        await FaceSDKModule.stopCamera();
    }
```

#### 2.3 Duplicate Face Check (1:N)
  > Android

  Use this when one face may only belong to one record. For example, if a face is already registered under employee ID `E-001`, the same face must not be registered under `E-002`.

  The SDK keeps the registered face templates in a native, in-memory **face gallery**. One `findDuplicateFaces` call compares a new face with **every template of every registered person** on a background thread and returns all IDs that match. You don't need to loop over persons in JavaScript or call `similarityCalculation` once per template.

  The gallery is held in memory only. Your app stays the owner of the data (for example SQLite) and loads it into the SDK on the registration screen.

##### API

  | Method | Description | Resolves to |
  |------------------|------------------|------------------|
  | `loadFaceGallery(persons)` | Replaces the gallery. `persons` is `[{ id, templates }]`. `id` is a string or number, and `templates` is one Base64 template or an array of them. Entries with the same `id` are merged, so you can pass one row per template. | `{ persons, templates }` |
  | `addToFaceGallery(id, templates)` | Adds templates (one Base64 string or an array) to one ID, creating the ID if needed. Call it after a registration is saved. | `{ persons, templates }` |
  | `removeFromFaceGallery(id)` | Removes one ID, for example after a record is deleted. | `true` if the ID existed |
  | `clearFaceGallery()` | Removes everything. | `{ persons: 0, templates: 0 }` |
  | `getFaceGalleryInfo()` | Current gallery size. | `{ persons, templates }` |
  | `findDuplicateFaces(template, options)` | Compares one face template with the whole gallery. | `[{ id, score, matchedTemplates, totalTemplates }]`, best match first. An empty array means no duplicate. |

  `findDuplicateFaces` options:

  | Option | Default | Description |
  |------------------|------------------|------------------|
  | `threshold` | `0.8` | A template with similarity `>= threshold` counts as the same face. |
  | `excludeIds` | `[]` | IDs to skip. When you **update** the face of an existing record, pass that record's ID so its own old face isn't reported as a duplicate. |
  | `maxResults` | `0` (all) | Limit the number of returned matches. |

  In each match, `score` is the best similarity across that person's templates, and `matchedTemplates` is how many of that person's templates reached the threshold.

  Templates are the Base64 `templates` strings returned by `extractFaces` and by the `onFaceDetected` camera event. Save them exactly as returned; line breaks inside the Base64 string are fine.

  The gallery fails closed. If a template can't be decoded, or its size doesn't match the other templates (for example a corrupt database row, or a template created by an incompatible SDK version), the promise rejects with code `E_INVALID_TEMPLATE` and the gallery isn't changed. Don't continue registration without a successfully loaded gallery, otherwise duplicates can't be detected.

  TypeScript types are exported from `face-recognition-sdk`: `FaceGalleryPerson`, `FaceGalleryInfo`, `FindDuplicateFacesOptions`, and `DuplicateFaceMatch`.

##### Integration in a face registration screen

  The whole flow can run in one screen: activate and initialize the SDK, load all registered faces from SQLite, then check each captured face.

  **Step 1. Activate and initialize the SDK** once (for example when the screen opens):
  ```js
  import { FaceSDKModule } from 'face-recognition-sdk';

  let sdkReady = null;
  const ensureSDK = () => {
    if (!sdkReady) {
      sdkReady = (async () => {
        await FaceSDKModule.setActivation(LICENSE_KEY);
        await FaceSDKModule.initSDK();
      })().catch((error) => {
        sdkReady = null;
        throw error;
      });
    }
    return sdkReady;
  };
  ```

  **Step 2. Load all registered faces** from your database into the gallery. Each registered person can have several templates, stored as one row per template:
  ```js
  const loadRegisteredFaces = async () => {
    // e.g. SELECT staff_id, template FROM staffs_faces_templates WHERE semis_code = ?
    const rows = await loadTemplateRowsFromSQLite();

    const info = await FaceSDKModule.loadFaceGallery(
      rows.map((row) => ({ id: row.staff_id, templates: row.template }))
    );
    console.log(`Registered faces loaded: ${info.persons} persons, ${info.templates} templates`);
  };
  ```
  If this rejects, stop registration and show the error.

  **Step 3. Check every captured face for duplicates** before you accept it. With the live camera, do this in the `onFaceDetected` handler:
  ```js
  const DUPLICATE_THRESHOLD = 0.8;

  const checkDuplicate = async (face, currentEmployeeId) => {
    const matches = await FaceSDKModule.findDuplicateFaces(face.templates, {
      threshold: DUPLICATE_THRESHOLD,
      // When re-registering an existing employee, skip that employee's own old face.
      excludeIds: currentEmployeeId ? [currentEmployeeId] : [],
    });

    if (matches.length > 0) {
      // matches[0] is the most similar registered person.
      // e.g. pause capture and show "Already registered as <matches[0].id>".
      return matches;
    }

    return []; // Not registered under any other ID: OK to keep this face.
  };
  ```
  Only one comparison call is made per frame, regardless of how many persons and templates are registered. Process one frame at a time (skip new frames while a check is still running).

  If you register from a photo instead of the live camera, use `extractFaces(uri)` and check each returned face the same way.

  **Step 4. Keep the gallery up to date** after you save or delete a record:
  ```js
  // After the new employee's templates are saved to SQLite:
  await FaceSDKModule.addToFaceGallery(employeeId, savedTemplates); // string or string[]

  // When an employee's face is updated, replace the old templates:
  await FaceSDKModule.removeFromFaceGallery(employeeId);
  await FaceSDKModule.addToFaceGallery(employeeId, newTemplates);

  // After an employee record is deleted:
  await FaceSDKModule.removeFromFaceGallery(employeeId);
  ```
  Alternatively, call `loadFaceGallery` again each time the registration screen opens.

  The example app uses this flow when you tap **Enroll**: a photo whose face is already enrolled is rejected with a "Duplicate face" message. See [example/src/MainPage.tsx](example/src/MainPage.tsx).

