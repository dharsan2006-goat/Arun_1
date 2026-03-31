@echo off
echo ========================================
echo    BUILD REAL ANDROID APK
echo ========================================
echo.

echo Checking for Android Studio and SDK...
if not exist "%ANDROID_HOME%" (
    echo ERROR: Android SDK not found.
    echo.
    echo SOLUTION 1: Use Android Studio
    echo 1. Open Android Studio
    echo 2. File -^> Open -^> Select this folder
    echo 3. Build -^> Build Bundle(s)/APK(s) -^> Build APK(s)
    echo.
    echo SOLUTION 2: Install Android SDK
    echo Download Android Studio: https://developer.android.com/studio
    echo.
    pause
    exit /b 1
)

echo Android SDK found: %ANDROID_HOME%
echo.

echo Checking for Gradle...
if not exist "gradlew.bat" (
    echo ERROR: Gradle wrapper not found.
    pause
    exit /b 1
)

echo Building APK with Gradle...
echo.

REM Try to build
call gradlew.bat assembleDebug

if exist "app\build\outputs\apk\debug\app-debug.apk" (
    echo.
    echo ========================================
    echo SUCCESS! APK BUILT SUCCESSFULLY!
    echo ========================================
    echo.
    echo APK Location: app\build\outputs\apk\debug\app-debug.apk
    echo.
    echo Copying to easy location...
    if not exist "apk" mkdir apk
    copy "app\build\outputs\apk\debug\app-debug.apk" "apk\ReviewAnalyzer-Working.apk"
    echo.
    echo APK ready at: apk\ReviewAnalyzer-Working.apk
    echo.
    echo You can now install this APK on your phone!
) else (
    echo.
    echo ========================================
    echo BUILD FAILED
    echo ========================================
    echo.
    echo Please use Android Studio to build the APK:
    echo 1. Open this folder in Android Studio
    echo 2. Build -^> Build Bundle(s)/APK(s) -^> Build APK(s)
    echo 3. APK will be in app/build/outputs/apk/debug/
)

echo.
pause
