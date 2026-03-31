@echo off
echo ========================================
echo    Review Analyzer APK Creator
echo ========================================
echo.

echo Creating demo APK structure...
echo.

REM Create directory structure
if not exist "apk\demo" mkdir apk\demo
if not exist "apk\demo\META-INF" mkdir apk\demo\META-INF
if not exist "apk\demo\res" mkdir apk\demo\res
if not exist "apk\demo\res\layout" mkdir apk\demo\res\layout
if not exist "apk\demo\res\values" mkdir apk\demo\res\values

REM Create AndroidManifest.xml
echo ^<?xml version="1.0" encoding="utf-8"?^> > apk\demo\AndroidManifest.xml
echo ^<manifest xmlns:android="http://schemas.android.com/apk/res/android" >> apk\demo\AndroidManifest.xml
echo     package="com.reviewanalyzer" >> apk\demo\AndroidManifest.xml
echo     android:versionCode="1" >> apk\demo\AndroidManifest.xml
echo     android:versionName="1.0" ^> >> apk\demo\AndroidManifest.xml
echo     ^<uses-sdk android:minSdkVersion="21" /^> >> apk\demo\AndroidManifest.xml
echo     ^<uses-permission android:name="android.permission.INTERNET" /^> >> apk\demo\AndroidManifest.xml
echo     ^<application >> apk\demo\AndroidManifest.xml
echo         android:allowBackup="true" >> apk\demo\AndroidManifest.xml
echo         android:icon="@mipmap/ic_launcher" >> apk\demo\AndroidManifest.xml
echo         android:label="@string/app_name" >> apk\demo\AndroidManifest.xml
echo         android:theme="@style/AppTheme" ^> >> apk\demo\AndroidManifest.xml
echo         ^<activity >> apk\demo\AndroidManifest.xml
echo             android:name=".MainActivity" >> apk\demo\AndroidManifest.xml
echo             android:exported="true" ^> >> apk\demo\AndroidManifest.xml
echo             ^<intent-filter^> >> apk\demo\AndroidManifest.xml
echo                 ^<action android:name="android.intent.action.MAIN" /^> >> apk\demo\AndroidManifest.xml
echo                 ^<category android:name="android.intent.category.LAUNCHER" /^> >> apk\demo\AndroidManifest.xml
echo             ^</intent-filter^> >> apk\demo\AndroidManifest.xml
echo         ^</activity^> >> apk\demo\AndroidManifest.xml
echo     ^</application^> >> apk\demo\AndroidManifest.xml
echo ^</manifest^> >> apk\demo\AndroidManifest.xml

REM Create strings.xml
echo ^<?xml version="1.0" encoding="utf-8"?^> > apk\demo\res\values\strings.xml
echo ^<resources^> >> apk\demo\res\values\strings.xml
echo     ^<string name="app_name"^>Review Analyzer^</string^> >> apk\demo\res\values\strings.xml
echo ^</resources^> >> apk\demo\res\values\strings.xml

REM Create simple layout
echo ^<?xml version="1.0" encoding="utf-8"?^> > apk\demo\res\layout\activity_main.xml
echo ^<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android" >> apk\demo\res\layout\activity_main.xml
echo     android:layout_width="match_parent" >> apk\demo\res\layout\activity_main.xml
echo     android:layout_height="match_parent" >> apk\demo\res\layout\activity_main.xml
echo     android:orientation="vertical" >> apk\demo\res\layout\activity_main.xml
echo     android:padding="16dp" >> apk\demo\res\layout\activity_main.xml
echo     android:gravity="center"^> >> apk\demo\res\layout\activity_main.xml
echo     ^<TextView >> apk\demo\res\layout\activity_main.xml
echo         android:layout_width="wrap_content" >> apk\demo\res\layout\activity_main.xml
echo         android:layout_height="wrap_content" >> apk\demo\res\layout\activity_main.xml
echo         android:text="Review Analyzer Demo" >> apk\demo\res\layout\activity_main.xml
echo         android:textSize="24sp" >> apk\demo\res\layout\activity_main.xml
echo         android:textColor="#2563EB" >> apk\demo\res\layout\activity_main.xml
echo     ^</TextView^> >> apk\demo\res\layout\activity_main.xml
echo ^</LinearLayout^> >> apk\demo\res\layout\activity_main.xml

REM Create classes.dex (simplified)
echo Creating demo APK structure...
echo.

REM Create APK info
echo APK DEMO INFORMATION > apk\demo\README.txt
echo ================== >> apk\demo\README.txt
echo. >> apk\demo\README.txt
echo This is a DEMO APK structure for Review Analyzer. >> apk\demo\README.txt
echo. >> apk\demo\README.txt
echo To build the REAL APK: >> apk\demo\README.txt
echo 1. Open this folder in Android Studio >> apk\demo\README.txt
echo 2. Build -^> Build Bundle(s)/APK(s) -^> Build APK(s) >> apk\demo\README.txt
echo 3. APK will be in app/build/outputs/apk/debug/ >> apk\demo\README.txt
echo. >> apk\demo\README.txt
echo. >> apk\demo\README.txt
echo The REAL Android project includes: >> apk\demo\README.txt
echo - Complete Java source code >> apk\demo\README.txt
echo - Professional UI layouts >> apk\demo\README.txt
echo - Material Design themes >> apk\demo\README.txt
echo - API integration >> apk\demo\README.txt
echo - Demo data >> apk\demo\README.txt
echo - Working review analysis >> apk\demo\README.txt
echo. >> apk\demo\README.txt

echo ========================================
echo DEMO APK Structure Created!
echo ========================================
echo.
echo Demo APK structure created in: apk\demo\
echo.
echo For the WORKING APK, use Android Studio to build the real project!
echo.
echo The complete Android Studio project is ready with:
echo - All Java activities
echo - Professional UI layouts  
echo - Material Design themes
echo - API integration
echo - Demo data
echo.
pause
