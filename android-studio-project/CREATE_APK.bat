@echo off
echo ========================================
echo    Review Analyzer APK Builder
echo ========================================
echo.

echo Checking for Android SDK...
if not exist "%ANDROID_HOME%" (
    echo ERROR: ANDROID_HOME environment variable is not set.
    echo Please install Android Studio and set ANDROID_HOME.
    echo.
    echo Example: set ANDROID_HOME=C:\Users\%USERNAME%\AppData\Local\Android\Sdk
    echo.
    pause
    exit /b 1
)

echo Android SDK found: %ANDROID_HOME%
echo.

echo Creating APK directory...
if not exist "apk" mkdir apk
echo.

echo Building APK...
echo.

REM Try to build with gradle
if exist "gradlew.bat" (
    echo Using Gradle Wrapper...
    call gradlew.bat assembleDebug
) else (
    echo Gradle wrapper not found. Please use Android Studio to build.
    echo.
    echo Instructions:
    echo 1. Open Android Studio
    echo 2. File -^> Open -^> Select this folder
    echo 3. Build -^> Build Bundle(s)/APK(s) -^> Build APK(s)
    echo.
    pause
    exit /b 1
)

echo.
echo ========================================
echo APK Build Process Complete!
echo ========================================
echo.

if exist "app\build\outputs\apk\debug\app-debug.apk" (
    echo SUCCESS: APK created successfully!
    echo Location: app\build\outputs\apk\debug\app-debug.apk
    echo.
    echo Copying APK to apk folder...
    copy "app\build\outputs\apk\debug\app-debug.apk" "apk\ReviewAnalyzer-v1.0.apk"
    echo APK copied to: apk\ReviewAnalyzer-v1.0.apk
    echo.
    echo You can now install this APK on your Android device!
) else (
    echo ERROR: APK build failed. Please check the errors above.
    echo.
    echo Alternative: Use Android Studio to build the APK manually.
)

echo.
pause
