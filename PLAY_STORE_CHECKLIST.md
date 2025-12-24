# 🚀 Fietslampie - Play Store Launch Checklist

## ✅ COMPLETED

### App Development
- [x] Core functionality (red screen, flashlight, brightness)
- [x] Multi-language support (7 languages)
- [x] Proper permissions handling
- [x] Custom app icon (all densities)
- [x] Ko-fi support link integrated
- [x] Privacy-focused (zero data collection)

### Technical Setup
- [x] Keystore created (`fietslampie-release-key.jks`)
- [x] Signing configuration added to build.gradle.kts
- [x] ProGuard enabled for code optimization
- [x] Version code: 1, Version name: 1.0

### Assets Ready
- [x] App icon (512x512) - `ic_launcher_playstore.png`
- [x] All mipmap icon densities generated
- [x] Source files backed up (`icon.xcf`, `icon-512.png`)

---

## 📋 STILL NEEDED FOR PLAY STORE

### 1. Privacy Policy (CRITICAL)
- [ ] Update `PRIVACY_POLICY.md` with your contact email
- [ ] Host privacy policy online (one of these):
  - **GitHub Pages** (free, easy): https://pages.github.com/
  - **Google Sites** (free): https://sites.google.com/
  - Your own website
  - Simple hosting like Netlify/Vercel (free)
- [ ] Save the URL - you'll need it for Play Console

**Current status:** Privacy policy file exists but needs:
1. Replace `[YOUR_EMAIL_HERE]` with actual email
2. Host it online and get URL

---

### 2. Store Listing Graphics

#### A. Feature Graphic (REQUIRED) 📸
- [ ] Create 1024 x 500 px image
- **Tools you can use:**
  - Canva (free templates): https://www.canva.com/
  - Figma (free): https://www.figma.com/
  - GIMP (free desktop app)
  - Photoshop (paid)
- **Design ideas:**
  - Split screen: Left = phone with red screen, Right = cyclist at night
  - Use app colors: Red (#E53935), Black, White
  - Text: "Fietslampie - Emergency Bike Light"
  - Include 🚲 and 🔦 emojis

**Time estimate:** 30-60 minutes (or hire on Fiverr for $5-20)

#### B. Screenshots (REQUIRED) 📱
- [ ] Take 2-8 screenshots of the app
- **What to capture:**
  1. Main screen with title & instructions (black background)
  2. Emergency mode active (full red screen)
  3. Optional: Different language versions
  4. Optional: Permission dialog

**How to do it:**
```bash
# Take screenshots on your device, then pull them:
adb shell screencap -p /sdcard/screenshot1.png
adb pull /sdcard/screenshot1.png ~/Desktop/
```
Or just use your phone's screenshot feature and transfer them.

**Requirements:**
- Format: PNG or JPEG
- Min: 320px, Max: 3840px
- Aspect ratio: 16:9 or 9:16

**Time estimate:** 10-15 minutes

---

### 3. Build Release Bundle

#### Set Environment Variables
```bash
export KEYSTORE_PASSWORD="your_keystore_password"
export KEY_PASSWORD="your_key_password"
```

#### Build the Release AAB
```bash
cd /home/robin/IdeaProjects/FietsLampie
./gradlew bundleRelease
```

**Output will be:** `app/build/outputs/bundle/release/app-release.aab`

This is what you upload to Google Play (NOT the APK).

**Time estimate:** 2-3 minutes

---

### 4. Google Play Console Setup

#### Create Developer Account (if new)
- [ ] Go to: https://play.google.com/console
- [ ] Pay $25 one-time registration fee
- [ ] Complete account setup

#### Create New App
- [ ] Click "Create app"
- [ ] App name: **Fietslampie**
- [ ] Default language: **English (United States)** or **Dutch**
- [ ] App type: **App**
- [ ] Free/Paid: **Free**

---

### 5. Complete Store Listing

#### App Details
- [ ] **Short description** (80 chars max):
```
Emergency bike light using your phone's screen and flashlight. Stay safe!
```

- [ ] **Full description** (4000 chars max):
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

☕ Support the developer: https://ko-fi.com/bobsico
```

- [ ] **App category:** Tools (or Transportation)
- [ ] **Tags/Keywords:** bicycle, bike light, flashlight, emergency, safety, cycling

#### Graphics Upload
- [ ] Upload feature graphic (1024x500)
- [ ] Upload app icon (512x512) - already have this!
- [ ] Upload 2-8 screenshots

---

### 6. Content Rating
- [ ] Complete the questionnaire
- Expected rating: **Everyone**
- Questions to answer:
  - Violence: No
  - User-generated content: No
  - Social features: No
  - Location sharing: No
  - Personal info collection: No
  - Gambling: No
  - Unrestricted web access: No (only opens Ko-fi link)

**Time estimate:** 5 minutes

---

### 7. App Content & Data Safety

#### Privacy Policy
- [ ] Add your hosted privacy policy URL

#### Data Safety Section
Declare:
- [ ] **No data collected or shared**
- [ ] **Data encryption:** Not applicable
- [ ] **Data deletion:** Not applicable (no data stored)

#### Ads
- [ ] Declare: **No ads**

---

### 8. Pricing & Distribution
- [ ] Select countries (suggest: Worldwide or focus on EU/US)
- [ ] Confirm app is free
- [ ] Check "Designed for Families" if applicable (probably not needed)

---

### 9. Upload Release Bundle
- [ ] Go to "Production" → "Create new release"
- [ ] Upload `app-release.aab`
- [ ] Release notes (can be simple):
```
Initial release of Fietslampie - Emergency Bike Light
• Bright red screen for rear visibility
• Flashlight activation
• Multi-language support
• Simple, privacy-focused emergency solution
```

---

### 10. Submit for Review
- [ ] Review all sections (Play Console will show completion status)
- [ ] Click "Submit for review"
- [ ] Wait 1-7 days for approval (usually 1-3 days)

---

## 🎯 QUICK START GUIDE

### Absolute Minimum to Submit (1-2 hours):

1. **Privacy Policy** (15 min)
   - Update email in PRIVACY_POLICY.md
   - Upload to GitHub Pages or Google Sites
   - Get URL

2. **Screenshots** (15 min)
   - Take 2-3 screenshots on your phone
   - Transfer to computer

3. **Feature Graphic** (30-60 min)
   - Create on Canva using free template
   - Or hire someone on Fiverr ($5-20, done in hours)

4. **Build & Upload** (10 min)
   - Build release bundle
   - Upload to Play Console

5. **Fill Store Listing** (20 min)
   - Copy/paste descriptions
   - Upload graphics
   - Complete content rating

6. **Submit** (5 min)
   - Review and submit

---

## 📞 CHECKLIST SUMMARY

**Must have before submitting:**
- [ ] Privacy policy URL
- [ ] Feature graphic (1024x500)
- [ ] 2+ screenshots
- [ ] Release bundle (.aab file)
- [ ] Google Play Developer account ($25)

**Time to complete:** 2-4 hours total
**Review time:** 1-7 days
**Total time to published:** ~1-2 weeks

---

## 💡 TIPS

- **First time?** Use "Internal Testing" track first (instant, up to 100 testers)
- **Screenshots:** You can use Android Studio emulator or your device
- **Feature graphic:** Canva has "Google Play Feature Graphic" templates!
- **Testing:** Install the release bundle locally first to verify everything works

---

## 🆘 NEED HELP?

- **Graphics design:** Fiverr.com (search "app store graphics")
- **Privacy policy hosting:** GitHub Pages tutorial: https://pages.github.com/
- **Play Console help:** https://support.google.com/googleplay/android-developer

---

Ready to build your release bundle? Run:
```bash
export KEYSTORE_PASSWORD="your_password"
export KEY_PASSWORD="your_key_password"
cd /home/robin/IdeaProjects/FietsLampie
./gradlew bundleRelease
```
