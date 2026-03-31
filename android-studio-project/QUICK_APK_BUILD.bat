@echo off
echo ========================================
echo    ANDROID APK BUILDER FOR MOBILE
echo ========================================
echo.

echo Checking system...
echo.

REM Check if Android Studio is installed
if exist "C:\Program Files\Android\Android Studio\bin\studio64.exe" (
    echo ✅ Android Studio found at: C:\Program Files\Android\Android Studio
    set STUDIO_PATH="C:\Program Files\Android\Android Studio\bin\studio64.exe"
) else if exist "C:\Program Files (x86)\Android\Android Studio\bin\studio64.exe" (
    echo ✅ Android Studio found at: C:\Program Files (x86)\Android\Android Studio
    set STUDIO_PATH="C:\Program Files (x86)\Android\Android Studio\bin\studio64.exe"
) else (
    echo ❌ Android Studio not found
    echo.
    echo PLEASE INSTALL ANDROID STUDIO FIRST:
    echo 1. Download: https://developer.android.com/studio
    echo 2. Install Android Studio
    echo 3. Run this script again
    echo.
    pause
    exit /b 1
)

echo.
echo Opening Android Studio with your project...
echo.

REM Open Android Studio with the project
%STUDIO_PATH% "%CD%"

echo.
echo ========================================
echo ANDROID STUDIO OPENED!
echo ========================================
echo.
echo FOLLOW THESE STEPS IN ANDROID STUDIO:
echo.
echo 1. Wait for Gradle sync to complete (2-3 minutes)
echo 2. Click Build → Build Bundle(s)/APK(s) → Build APK(s)
echo 3. Wait for build to complete (1-2 minutes)
echo 4. Find APK at: app\build\outputs\apk\debug\app-debug.apk
echo 5. Copy APK to your phone and install
echo.
echo Your APK will be ready in about 5 minutes!
echo.

echo Creating APK folder...
if not exist "apk" mkdir apk

echo.
echo 📱 APK will be created at:
echo    app\build\outputs\apk\debug\app-debug.apk
echo.
echo 📱 Also copied to:
echo    apk\ReviewAnalyzer-Mobile.apk
echo.

echo Waiting for you to build in Android Studio...
echo Press any key when APK is built to copy it...
pause

REM Copy APK if it exists
if exist "app\build\outputs\apk\debug\app-debug.apk" (
    echo ✅ APK found! Copying to apk folder...
    copy "app\build\outputs\apk\debug\app-debug.apk" "apk\ReviewAnalyzer-Mobile.apk"
    echo ✅ APK copied to: apk\ReviewAnalyzer-Mobile.apk
    echo.
    echo 🎉 SUCCESS! Your APK is ready for mobile phone!
    echo 📱 Install this file on your Android device:
    echo    apk\ReviewAnalyzer-Mobile.apk
) else (
    echo ❌ APK not found yet. Please complete the build in Android Studio.
)

echo.
pause
