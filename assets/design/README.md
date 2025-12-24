# Fietslampie Design Assets

This folder contains the source design files and high-resolution versions of the app icon.

## Files

### Source Files
- **icon.xcf** - GIMP source file for the app icon (editable)
- **icon-512.png** - Original high-resolution PNG export (512x512 or larger)

### Play Store Assets
- **ic_launcher_playstore.png** - 512x512 PNG for Google Play Store listing (required)

## Icon Specifications

### Current Implementation
The app icon has been automatically generated in all required sizes:

#### Launcher Icons (Mipmap)
- **mdpi**: 48x48 px
- **hdpi**: 72x72 px
- **xhdpi**: 96x96 px
- **xxhdpi**: 144x144 px
- **xxxhdpi**: 192x192 px

All icons are placed in:
- `app/src/main/res/mipmap-{density}/ic_launcher.png`
- `app/src/main/res/mipmap-{density}/ic_launcher_round.png`

### Play Store High-Res Icon
- **Size**: 512 x 512 pixels
- **Format**: 32-bit PNG
- **Location**: `assets/design/ic_launcher_playstore.png`
- **Usage**: Upload to Google Play Console

## Editing the Icon

1. Open `icon.xcf` in GIMP
2. Make your changes
3. Export as PNG (File → Export As)
4. Save as `icon-512.png` at 512x512 or larger
5. Run the icon generation script (see below)

## Regenerating Icons

If you update the icon design, regenerate all sizes:

```bash
cd /home/robin/IdeaProjects/FietsLampie

# From the high-res source
SOURCE="assets/design/icon-512.png"

# Generate all mipmap sizes
convert $SOURCE -resize 48x48   app/src/main/res/mipmap-mdpi/ic_launcher.png
convert $SOURCE -resize 72x72   app/src/main/res/mipmap-hdpi/ic_launcher.png
convert $SOURCE -resize 96x96   app/src/main/res/mipmap-xhdpi/ic_launcher.png
convert $SOURCE -resize 144x144 app/src/main/res/mipmap-xxhdpi/ic_launcher.png
convert $SOURCE -resize 192x192 app/src/main/res/mipmap-xxxhdpi/ic_launcher.png

# Generate round icons (copy from regular)
for dir in mipmap-mdpi mipmap-hdpi mipmap-xhdpi mipmap-xxhdpi mipmap-xxxhdpi; do
  cp app/src/main/res/$dir/ic_launcher.png app/src/main/res/$dir/ic_launcher_round.png
done

# Generate Play Store icon
convert $SOURCE -resize 512x512 assets/design/ic_launcher_playstore.png

echo "✅ All icons regenerated!"
```

## Design Notes

### Current Design
- Red circular background (#E53935 or similar)
- White icon/symbol in center
- Clean, simple, recognizable at small sizes
- Works well on light and dark backgrounds

### Design Guidelines
- Keep it simple - must be recognizable at 48x48 pixels
- Use high contrast
- Avoid fine details or thin lines
- Test on both light and dark backgrounds
- Consider the adaptive icon "safe zone" (center 66% of canvas)

## Adaptive Icons

Android 8.0+ uses adaptive icons with separate background and foreground layers.

Current configuration in `app/src/main/res/mipmap-anydpi-v26/ic_launcher.xml`:
- Background: Solid color (black)
- Foreground: Vector drawable

To use the PNG icon instead of vector, update the XML files to reference the mipmap PNGs.

## Play Store Requirements

For Google Play Store submission, you need:
- ✅ High-res icon: 512x512 PNG (we have this!)
- ✅ Feature graphic: 1024x500 PNG (still needed)
- ✅ Screenshots: 2-8 images (still needed)

See `STORE_ASSETS.md` for complete requirements.
