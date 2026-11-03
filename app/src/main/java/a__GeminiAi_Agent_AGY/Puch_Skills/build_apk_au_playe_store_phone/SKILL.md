---
name: build_apk_au_playe_store_phone
description: Compile and deploy the Tahfid Quran application APK to the connected phone's Playe_Store/app_tahfid/ storage folder. Default creates a single APK named 'تطبيق ابو الحازم بلتحفيظ القران الكريم.apk' without zip archive. Supports building Amine if explicitly specified.
---

# Skill - Build APK and Deploy to Playe Store Phone (Tahfid App)

This skill instructs the assistant on how to compile the Tahfid application (single APK by default: `تطبيق ابو الحازم بلتحفيظ القران الكريم.apk`), cleanly stop lingering daemon processes before building, avoid ZIP compression, and deploy directly to the connected phone's SD Card under the `Playe_Store/app_tahfid/<VERSION>/` directory.

---

## Trigger Phrases
- "b+1"
- "b_+1"
- "b_v+1"
- "b_0"
- "build_PS"
- "build_apk_au_playe_store_phone"
- "build_tahfid"
- "b_tahfid"
- "bt_"

*(Note: The user can append `abdelwahab` or `amine` to these triggers if a specific target is desired, e.g.: `b_0 amine`, `b+1 amine`.)*

---

## Steps to Execute

### 1. Clean Lingering Processes ("colle proces" / Kill Daemon Processes)
Before starting the build, cleanly terminate any lingering Gradle or Java background processes to prevent file locks, AAPT2 resource collisions (`merged.dir\values\values.xml`), and `stop command received` daemon aborts:
```powershell
Stop-Process -Name java -Force -ErrorAction SilentlyContinue
```

### 2. Verify Active Branch / Application Type
Verify that you are on the `app_tahfid_quran` branch or that the project is configured for the Tahfid app:
```powershell
git branch --show-current
```

### 3. Parse the User Request
Determine two things from the user's prompt:
1. **Version Increment**: Does the trigger imply a version bump (`b+1`, `b_+1`, `b_v+1`) or building the current version (`b_0`, `build_PS`)?
2. **Target App**: 
   - **Default**: If neither is specified or Abdelwahab is specified, compile **ONLY ONE APK** named `تطبيق ابو الحازم بلتحفيظ القران الكريم.apk`.
   - **Amine**: If `amine` is explicitly specified in the prompt, compile for Amine using `abdelmomen_madrasa_Compt_KeyId`.

### 4. Read and Handle the Application Version Name
Extract the current `versionName` value from [app/build.gradle.kts](file:///C:/Users/Abou%20Mohamed/AndroidStudioProjects/Light_App_Controles/app/build.gradle.kts) (e.g. `1.13.6`).

- **If the trigger requests a version bump (e.g., `b+1`, `b_+1`, `b_v+1`)**:
  1. Parse the version to get the major, minor, and patch (e.g., `1`, `13`, `6` from `1.13.6`).
  2. Increment the patch version by 1 (e.g., `6` becomes `7`, resulting in `1.13.7`).
  3. Format the current month, day, hour, and minute as `MM_dd.HH_mm` (e.g., `06_17.15_44`).
  4. Form the new version name: `<Major>.<Minor>.<IncrementedPatch>.<Month>_<Day>.<Hour>_<Minute>` (e.g. `1.13.7.06_17.15_44`).
  5. Append `.app_tahfid` suffix to the end of the new version name (e.g. `1.13.8.06_29.00_44.app_tahfid`).
  6. Back up `app/build.gradle.kts` and temporarily replace the `versionName` line in `app/build.gradle.kts` with this new value.
- **If the trigger is standard (e.g., `b_0`, `build_PS`)**:
  1. Use the existing `versionName` (e.g. `1.13.6`) as `<VERSION>`. No modifications to `app/build.gradle.kts` are needed.

### 5. Compile and Export Single Tahfid APK
1. Back up `M00CentralParametresOfAllApps.kt` if not already done.
2. Ensure [M00CentralParametresOfAllApps.kt](file:///C:/Users/Abou%20Mohamed/AndroidStudioProjects/Light_App_Controles/app/src/main/java/com/example/light_app_controles/Models/M00CentralParametresOfAllApps.kt) has:
   - For Default / Abdelwahab:
     ```kotlin
     val au_Lence_Set_Compt_Ac_KeyId: String = Compts.AbdelwahabTravailleChezGros_KeyId.keyId,
     ```
   - If Amine was explicitly requested:
     ```kotlin
     val au_Lence_Set_Compt_Ac_KeyId: String = abdelmomen_madrasa_Compt_KeyId,
     ```
3. Run the Gradle wrapper script to compile (without `--parallel` or `--configuration-cache` to avoid resource locking and Kapt conflicts on low-RAM machines):
   ```powershell
   .\gradlew.bat assembleDebug --offline --build-cache
   ```
4. Create the destination directory on Desktop:
   ```powershell
   New-Item -ItemType Directory -Force -Path "C:\Users\Abou Mohamed\Desktop\Playe_Store\app_tahfid\<VERSION>"
   ```
5. Copy the compiled APK directly into the `<VERSION>` directory with the single APK name:
   - For Default / Abdelwahab:
     ```powershell
     Copy-Item -Path "app\build\outputs\apk\debug\app-debug.apk" -Destination "C:\Users\Abou Mohamed\Desktop\Playe_Store\app_tahfid\<VERSION>\تطبيق ابو الحازم بلتحفيظ القران الكريم.apk" -Force
     ```
   - For Amine (if explicitly requested):
     ```powershell
     Copy-Item -Path "app\build\outputs\apk\debug\app-debug.apk" -Destination "C:\Users\Abou Mohamed\Desktop\Playe_Store\app_tahfid\<VERSION>\تطبيق ابو الحازم بلتحفيظ القران الكريم الاستاذ امين.apk" -Force
     ```

### 6. Revert Source Files
Revert both `app/build.gradle.kts` (if modified) and `M00CentralParametresOfAllApps.kt` to their original states using your backups.

### 7. Deploy Raw Folder via ADB (NO ZIP Archive)
> **IMPORTANT**: Do NOT compress or generate any `.zip` archive. Push the raw `<VERSION>` folder containing the single APK directly to the phone's SD Card:
```powershell
& "C:\Users\Abou Mohamed\AppData\Local\Android\Sdk\platform-tools\adb.exe" shell mkdir -p /sdcard/Abdelwahab_jeMla.com/Playe_Store/app_tahfid/<VERSION>/
& "C:\Users\Abou Mohamed\AppData\Local\Android\Sdk\platform-tools\adb.exe" push "C:\Users\Abou Mohamed\Desktop\Playe_Store\app_tahfid\<VERSION>\" "/sdcard/Abdelwahab_jeMla.com/Playe_Store/app_tahfid/<VERSION>"
```

### 8. Report Success
Provide the user with a concise summary showing:
- **Branche Active** : The active Git branch verified in step 2.
- **Version Détectée** : The versionName read from `build.gradle.kts`.
- **Cible compilée** : Single APK (`تطبيق ابو الحازم بلتحفيظ القران الكريم.apk`).
- **Chemin de l'export local** : Clickable link to the local folder on Desktop.
- **Chemin de déploiement SD Card** : The destination path on the Android device (`/sdcard/Abdelwahab_jeMla.com/Playe_Store/app_tahfid/<VERSION>/`).
- **Confirmation de transfert** : Confirmation that compilation succeeded and the APK folder was pushed to the phone without zip archiving.
