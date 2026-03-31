# Review Analyzer - Android App

## 📱 Complete Android Studio Project for Fake Review Detection

### 🚀 **Hackathon-Ready Android Application**

This is a **complete native Android app** built with Android Studio that analyzes fake reviews using AI technology.

## **📋 Features Implemented**

### **✅ Core Features**
- **Platform Selection**: Amazon, Flipkart, OpSpam Dataset
- **Product Browsing**: Search and select products
- **Review Analysis**: Detailed analysis with confidence scores
- **Custom Review Input**: Analyze any review text
- **Batch Processing**: Analyze multiple reviews at once

### **✅ Advanced Features**
- **Word Highlighting**: Shows suspicious/important words
- **Confidence Scores**: Percentage-based predictions
- **Detailed Reasoning**: Explains why review is fake/real
- **Key Indicators**: Lists suspicious patterns
- **Material Design**: Modern Android UI
- **Responsive Design**: Works on all screen sizes

### **✅ Technical Features**
- **Native Android**: Java + Android Studio
- **Material Design**: Google's design language
- **RecyclerView**: Efficient list display
- **Retrofit**: REST API integration
- **Offline Support**: Local caching
- **Touch Gestures**: Swipe, tap, long press

## **🛠️ How to Build APK**

### **Step 1: Open in Android Studio**
```bash
# Open Android Studio
# File → Open → Select android-studio-project folder
```

### **Step 2: Build APK**
```bash
# In Android Studio:
# Build → Build Bundle(s)/APK(s) → Build APK(s)
# Or use command line:
./gradlew assembleDebug
```

### **Step 3: Find APK**
```
Location: app/build/outputs/apk/debug/app-debug.apk
```

## **📱 App Structure**

### **🎯 Main Screens**
1. **Home Screen**: Platform selection
2. **Platform Screen**: Choose e-commerce platform
3. **Product Screen**: Browse and search products
4. **Analysis Screen**: Detailed review breakdowns
5. **Custom Screen**: Analyze any review

### **🔧 Technical Architecture**
```
android-studio-project/
├── app/
│   ├── src/main/
│   │   ├── java/com/reviewanalyzer/
│   │   │   ├── MainActivity.java
│   │   │   ├── PlatformActivity.java
│   │   │   ├── ProductActivity.java
│   │   │   ├── AnalysisActivity.java
│   │   │   ├── CustomReviewActivity.java
│   │   │   ├── models/ (Platform, Product, ReviewAnalysis)
│   │   │   ├── api/ (ApiService, RetrofitClient)
│   │   │   └── adapters/ (RecyclerView adapters)
│   │   ├── res/
│   │   │   ├── layout/ (XML layouts)
│   │   │   ├── values/ (strings, colors, themes)
│   │   │   └── drawable/ (icons, backgrounds)
│   │   └── AndroidManifest.xml
│   ├── build.gradle (App configuration)
│   └── proguard-rules.pro
├── build.gradle (Project configuration)
├── settings.gradle
└── gradle.properties
```

## **🎨 UI/UX Features**

### **Material Design Components**
- **Cards**: Modern card-based layouts
- **Buttons**: Material button styles
- **Toolbar**: Custom toolbar with navigation
- **RecyclerView**: Efficient list scrolling
- **TextInput**: Material input fields
- **Progress**: Loading indicators

### **Color Scheme**
- **Primary**: Blue (#2563EB)
- **Accent**: Purple (#3B82F6)
- **Success**: Green (#16A34A)
- **Warning**: Red (#DC2626)
- **Background**: Light gray (#F8FAFC)

## **🔌 API Integration**

### **Backend Connection**
- **Base URL**: Configurable server endpoint
- **Endpoints**: Platform, Product, Review analysis
- **Demo Mode**: Works without real server
- **Error Handling**: Network error management

### **API Endpoints**
```java
GET /platforms                    // Get platforms
GET /platforms/{platform}/products // Get products
POST /analyze-detailed             // Analyze single review
POST /batch-analyze               // Analyze multiple reviews
```

## **📊 Demo Data Included**

### **Sample Platforms**
- **Amazon**: iPhone 15, Samsung Galaxy S23, MacBook Air
- **Flipkart**: Xiaomi Redmi Note 12, Realme GT 2
- **OpSpam**: Sample dataset products

### **Sample Reviews**
- **10 Sample Reviews**: Mix of fake and real
- **Realistic Content**: Natural language patterns
- **Classification**: Fake/Real with confidence

## **🚀 Quick Start Commands**

### **Build Debug APK**
```bash
cd android-studio-project
./gradlew assembleDebug
```

### **Build Release APK**
```bash
cd android-studio-project
./gradlew assembleRelease
```

### **Install on Device**
```bash
# Debug APK
adb install app/build/outputs/apk/debug/app-debug.apk

# Release APK
adb install app/build/outputs/apk/release/app-release.apk
```

## **📱 Device Compatibility**

### **Minimum Requirements**
- **Android Version**: 5.0 (API 21) or higher
- **RAM**: 2GB recommended
- **Storage**: 50MB free space
- **Network**: Internet connection for API

### **Target Compatibility**
- **Android Version**: 14 (API 34)
- **Screen Sizes**: Phone, Tablet
- **Orientations**: Portrait, Landscape

## **🔧 Configuration**

### **Server URL**
Edit `ApiService.java` to change server:
```java
String BASE_URL = "http://YOUR_SERVER_IP:8000/";
```

### **App Settings**
- **Package Name**: com.reviewanalyzer
- **Version**: 1.0
- **Build Number**: 1

## **🎯 Hackathon Ready**

### **Perfect for Presentation**
- ✅ **Complete Working App**
- ✅ **Professional UI/UX**
- ✅ **Native Android Experience**
- ✅ **Real AI Technology**
- ✅ **Demo Data Included**
- ✅ **Easy to Demonstrate**

### **Key Selling Points**
- **AI-Powered**: BERT-based analysis
- **Multi-Platform**: Amazon, Flipkart support
- **Detailed Analysis**: Reasoning and indicators
- **Mobile-First**: Touch-optimized interface
- **Modern Design**: Material Design 3
- **Production Ready**: Complete app structure

## **📞 Support**

### **Common Issues**
- **Build Errors**: Check Android SDK versions
- **Network Issues**: Verify server URL
- **UI Issues**: Check layout constraints
- **Performance**: Enable ProGuard for release

### **Troubleshooting**
1. **Sync Project**: File → Sync Project with Gradle Files
2. **Clean Build**: Build → Clean Project
3. **Rebuild**: Build → Rebuild Project
4. **Invalidate Caches**: File → Invalidate Caches/Restart

---

## **🏆 Ready for Hackathon!**

This complete Android Studio project is ready to build into an APK and demonstrate at your hackathon tomorrow. 

**Key Features Working:**
- ✅ Platform selection
- ✅ Product browsing  
- ✅ Review analysis
- ✅ Word highlighting
- ✅ Confidence scores
- ✅ Detailed reasoning
- ✅ Professional UI

**Just open in Android Studio and build your APK!** 🚀
