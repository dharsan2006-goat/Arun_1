@echo off
echo ========================================
echo    ANDROID APP BUILD - NO WEBSITE
echo ========================================
echo.

echo 📱 Building Pure Android Application...
echo.

echo Checking for Android Studio...
if exist "C:\Program Files\Android\Android Studio\bin\studio64.exe" (
    echo ✅ Android Studio found!
    set STUDIO_PATH="C:\Program Files\Android\Android Studio\bin\studio64.exe"
    goto :open_project
) else if exist "C:\Program Files (x86)\Android\Android Studio\bin\studio64.exe" (
    echo ✅ Android Studio found!
    set STUDIO_PATH="C:\Program Files (x86)\Android\Android Studio\bin\studio64.exe"
    goto :open_project
) else (
    echo ❌ Android Studio not found
    echo.
    echo 📱 INSTALL ANDROID STUDIO:
    echo 1. Download: https://developer.android.com/studio
    echo 2. Install Android Studio
    echo 3. Run this script again
    echo.
    pause
    exit /b 1
)

:open_project
echo.
echo 🎯 Opening Android Studio with your project...
echo.

%STUDIO_PATH% "%CD%\android-studio-project"

echo.
echo ========================================
echo ANDROID STUDIO OPENED!
echo ========================================
echo.
echo 📱 BUILD YOUR ANDROID APK:
echo ==========================
echo.
echo 1. Wait for Gradle sync to complete (2-3 minutes)
echo 2. Build → Build Bundle(s)/APK(s) → Build APK(s)
echo 3. Wait for build to complete (1-2 minutes)
echo 4. Find APK: android-studio-project/app/build/outputs/apk/debug/app-debug.apk
echo 5. Install on your Android device
echo.
echo 🎯 YOUR ANDROID APP FEATURES:
echo =============================
echo ✅ Platform Selection (Amazon, Flipkart, OpSpam)
echo ✅ Product Browsing with Search
echo ✅ Review Analysis with AI
echo ✅ Word Highlighting
echo ✅ Confidence Scores (89.9%)
echo ✅ Custom Review Input
echo ✅ Material Design UI
echo ✅ Touch-Friendly Interface
echo ✅ Professional Navigation
echo ✅ RecyclerView for Lists
echo ✅ API Integration
echo ✅ Demo Data Included
echo.
echo 🏆 PERFECT FOR HACKATHON:
echo ========================
echo ✅ Complete native Android app
echo ✅ Professional UI/UX design
echo ✅ AI-powered review analysis
echo ✅ Demo data for presentation
echo ✅ Easy to install and show
echo ✅ No website components - pure Android!
echo.
echo 📱 APK LOCATION AFTER BUILD:
echo ===========================
echo android-studio-project/app/build/outputs/apk/debug/app-debug.apk
echo.
echo 🎉 Your pure Android app is ready!
echo ========================================
echo.

pause
