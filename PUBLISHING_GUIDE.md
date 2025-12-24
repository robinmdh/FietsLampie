# Publishing Fietslampie to Google Play Store

## ✅ Pre-Publication Checklist

### 1. App Signing & Release Build

#### Generate a Keystore (One-time setup)
```bash
keytool -genkey -v -keystore fietslampie-release-key.jks -keyalg RSA -keysize 2048 -validity 10000 -alias fietslampie
```

**Important**:
- Store the keystore file safely (don't lose it!)
- Remember the passwords
- Keep it out of version control (add to .gitignore)

#### Update app/build.gradle.kts for Release Signing

Add signing configuration to `app/build.gradle.kts`:

```kotlin
android {
    signingConfigs {
        create("release") {
            storeFile = file("../fietslampie-release-key.jks")
            storePassword = System.getenv("KEYSTORE_PASSWORD") ?: ""
            keyAlias = "fietslampie"
            keyPassword = System.getenv("KEY_PASSWORD") ?: ""
        }
    }

    buildTypes {
        release {
            signingConfig = signingConfigs.getByName("release")
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
}
```

#### Build Release APK/AAB
```bash
# For AAB (recommended by Google Play)
./gradlew bundleRelease

# For APK
./gradlew assembleRelease
```

Output location:
- AAB: `app/build/outputs/bundle/release/app-release.aab`
- APK: `app/build/outputs/apk/release/app-release.apk`

---

### 2. Required Assets

#### App Icon
- ✅ Already created: `ic_launcher.xml`
- Consider creating high-res versions for Play Store listing

#### Feature Graphic (1024 x 500 px)
- Required for Play Store listing
- Create a banner showing the app in action

#### Screenshots (Required)
- **Phone**: Minimum 2 screenshots (recommended 4-8)
- **7-inch tablet**: Optional but recommended
- **10-inch tablet**: Optional but recommended
- Dimensions: 16:9 or 9:16 aspect ratio
- Format: PNG or JPEG, 24-bit color

Take screenshots of:
1. Main screen with instructions
2. Emergency mode (red screen) active
3. Different language versions (optional)

#### App Preview Video (Optional)
- 30 seconds max
- YouTube link

---

### 3. Play Store Listing Content

#### Short Description (80 characters max)
```
Emergency bike light using your phone's screen and flashlight. Stay safe!
```

#### Full Description (4000 characters max)
```
🚲 Fietslampie - Emergency Bicycle Light 🔦

Cycling home without lights? Stay safe with Fietslampie!

FEATURES:
✅ Bright red screen for rear visibility
✅ Automatic flashlight activation
✅ Maximum brightness mode
✅ Simple one-tap activation
✅ Works offline - no internet required
✅ Zero data collection - complete privacy
✅ Multi-language support

HOW IT WORKS:
1. Tap the START button
2. Hold your phone above your shoulder
3. The red screen makes you visible from behind
4. The flashlight illuminates your path forward

SAFETY NOTICE:
This is an emergency solution. For regular cycling, use proper bike lights that meet legal requirements.

LANGUAGES:
English, Nederlands, Deutsch, Français, Español, Italiano, Dansk

PERMISSIONS:
• Camera: Required to control the flashlight only
• Wake Lock: Keeps screen on during use

PRIVACY:
Zero data collection. No analytics. No tracking. Open source.

Stay visible, stay safe! 🚴‍♂️
```

#### Categorization
- **Category**: Tools or Transportation
- **Content Rating**: Everyone
- **Tags**: bicycle, bike light, flashlight, emergency, safety, cycling

---

### 4. Privacy Policy

- ✅ Created: `PRIVACY_POLICY.md`
- **Action Required**:
  - Host it online (GitHub Pages, your website, etc.)
  - Update `[YOUR_EMAIL_HERE]` with actual contact email
  - Add the URL to Play Console

---

### 5. Content Rating Questionnaire

Answer Google's content rating questionnaire:
- No violence
- No user-generated content
- No social features
- No location sharing
- No personal information collection
- Should receive "Everyone" rating

---

### 6. App Version Management

Update version info in `app/build.gradle.kts`:
```kotlin
defaultConfig {
    versionCode = 1  // Increment for each release
    versionName = "1.0.0"  // User-visible version
}
```

---

### 7. Test Release (Recommended)

Before public release, use:
- **Internal Testing**: Up to 100 testers, instant rollout
- **Closed Testing**: Controlled group testing
- **Open Testing**: Public beta with opt-in

---

### 8. Legal Requirements

- [ ] Create or update contact email
- [ ] Verify you have rights to publish
- [ ] Agree to Google Play Developer Distribution Agreement
- [ ] Set up developer account ($25 one-time fee if new)

---

### 9. Store Listing Settings

#### Countries
- Select all countries or specific markets
- Consider EU if targeting European cyclists

#### Pricing
- Free (recommended for this app)

#### In-app Products
- None

#### Ads
- No ads

---

### 10. Pre-Launch Report

Google Play will run automated tests:
- Security vulnerabilities
- Performance issues
- Compatibility testing on multiple devices
- Review and fix any issues found

---

## 🚀 Publishing Steps

1. **Create Developer Account**
   - Visit: https://play.google.com/console
   - Pay $25 one-time fee (if new)

2. **Create New App**
   - Click "Create app"
   - Fill in app details

3. **Upload App Bundle**
   - Production → Create new release
   - Upload `.aab` file

4. **Complete Store Listing**
   - Add all required assets
   - Write descriptions
   - Add screenshots

5. **Set Content Rating**
   - Complete questionnaire
   - Get rating certificate

6. **Add Privacy Policy**
   - Host online and add URL

7. **Set Pricing & Distribution**
   - Select countries
   - Confirm as free

8. **Review & Submit**
   - Check all sections are complete
   - Submit for review
   - Wait 1-7 days for approval

---

## 📋 Current Status

### ✅ Completed
- [x] App functionality
- [x] Multi-language support
- [x] Privacy-focused design
- [x] Proper permissions
- [x] App icon
- [x] Privacy policy draft

### ⏳ TODO Before Publishing
- [ ] Generate release keystore
- [ ] Update privacy policy with contact email
- [ ] Host privacy policy online
- [ ] Create feature graphic (1024x500)
- [ ] Take screenshots (2-8 images)
- [ ] Write marketing copy
- [ ] Build signed release bundle
- [ ] Test on multiple devices
- [ ] Create developer account
- [ ] Submit to Play Store

---

## 🔗 Useful Links

- [Google Play Console](https://play.google.com/console)
- [App Bundle Guide](https://developer.android.com/guide/app-bundle)
- [Store Listing Guidelines](https://support.google.com/googleplay/android-developer/answer/9866151)
- [Content Rating](https://support.google.com/googleplay/android-developer/answer/9859655)
