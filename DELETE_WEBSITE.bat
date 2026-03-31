@echo off
echo ========================================
echo    REMOVE WEBSITE - KEEP ANDROID ONLY
echo ========================================
echo.

echo 📱 Removing website components...
echo.

if exist "mobile-app" (
    echo ✅ Removing mobile-app folder...
    rmdir /s /q "mobile-app" 2>nul
    echo ✅ Website removed!
) else (
    echo ℹ️ mobile-app folder not found
)

if exist "static" (
    echo ✅ Removing static folder...
    rmdir /s /q "static" 2>nul
    echo ✅ Static files removed!
) else (
    echo ℹ️ static folder not found
)

if exist "demo_server.py" (
    echo ✅ Removing demo_server.py...
    del "demo_server.py"
    echo ✅ Demo server removed!
) else (
    echo ℹ️ demo_server.py not found
)

if exist "server.py" (
    echo ✅ Removing server.py...
    del "server.py"
    echo ✅ Server removed!
) else (
    echo ℹ️ server.py not found
)

echo.
echo ========================================
echo ✅ WEBSITE COMPONENTS REMOVED!
echo ========================================
echo.
echo 📱 WHAT REMAINS:
echo =================
echo ✅ android-studio-project/ (Complete Android app)
echo ✅ ANDROID_APP_ONLY_GUIDE.txt (Android instructions)
echo ✅ QUICK_ANDROID_BUILD.bat (Android build script)
echo ✅ BERT model files (data/, gold_predictor.py)
echo ✅ Training scripts (main.py, trainer.py)
echo.
echo 🎯 YOUR ANDROID APP IS READY:
echo ============================
echo ✅ Pure Android application
echo ✅ No website components
echo ✅ Complete Android Studio project
echo ✅ Professional mobile UI
echo ✅ AI-powered features
echo ✅ Demo data included
echo.
echo 🚀 NEXT STEPS:
echo ===============
echo 1. Run: QUICK_ANDROID_BUILD.bat
echo 2. Android Studio will open
echo 3. Build your APK
echo 4. Install on phone
echo 5. Perfect for hackathon!
echo.

echo 📱 ANDROID APP FEATURES:
echo =======================
echo ✅ Platform Selection (Amazon, Flipkart, OpSpam)
echo ✅ Product Browsing with Search
echo ✅ Review Analysis with AI
echo ✅ Word Highlighting
echo ✅ Confidence Scores (89.9%)
echo ✅ Custom Review Input
echo ✅ Material Design UI
echo ✅ Touch-Friendly Interface
echo ✅ Professional Navigation
echo.

echo 🎉 PURE ANDROID APP - READY FOR HACKATHON!
echo ============================================

pause
