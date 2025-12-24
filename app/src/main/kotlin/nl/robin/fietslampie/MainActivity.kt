package nl.robin.fietslampie

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.hardware.camera2.CameraAccessException
import android.hardware.camera2.CameraManager
import android.os.Bundle
import android.provider.Settings
import android.util.Log
import android.view.WindowManager
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat

class MainActivity : ComponentActivity() {
    private var cameraManager: CameraManager? = null
    private var cameraId: String? = null
    private var isLightOn = false
    private var originalBrightness: Float = 0.5f
    private var originalBrightnessMode: Int = Settings.System.SCREEN_BRIGHTNESS_MODE_AUTOMATIC

    companion object {
        private const val TAG = "Fietslampie"
    }

    private val requestPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted: Boolean ->
        if (isGranted) {
            Log.d(TAG, "Camera permission granted")
            Toast.makeText(this, getString(R.string.permission_granted), Toast.LENGTH_SHORT).show()
        } else {
            Log.w(TAG, "Camera permission denied")
            Toast.makeText(this, getString(R.string.permission_denied), Toast.LENGTH_LONG).show()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Initialize camera manager for flashlight
        cameraManager = getSystemService(Context.CAMERA_SERVICE) as CameraManager
        try {
            val cameraIds = cameraManager?.cameraIdList
            Log.d(TAG, "Available cameras: ${cameraIds?.joinToString()}")

            cameraId = cameraIds?.firstOrNull { id ->
                val hasFlash = cameraManager?.getCameraCharacteristics(id)
                    ?.get(android.hardware.camera2.CameraCharacteristics.FLASH_INFO_AVAILABLE) == true
                Log.d(TAG, "Camera $id has flash: $hasFlash")
                hasFlash
            }

            if (cameraId != null) {
                Log.d(TAG, "Using camera ID: $cameraId for flashlight")
            } else {
                Log.e(TAG, "No camera with flash found!")
                Toast.makeText(this, getString(R.string.no_flashlight), Toast.LENGTH_LONG).show()
            }
        } catch (e: CameraAccessException) {
            Log.e(TAG, "Camera access exception", e)
            e.printStackTrace()
        }

        // Request camera permission if not granted
        val hasPermission = ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED
        Log.d(TAG, "Camera permission status: $hasPermission")

        if (!hasPermission) {
            Log.d(TAG, "Requesting camera permission")
            requestPermissionLauncher.launch(Manifest.permission.CAMERA)
        }

        // Store original brightness settings
        try {
            originalBrightness = Settings.System.getInt(
                contentResolver,
                Settings.System.SCREEN_BRIGHTNESS
            ) / 255f
            originalBrightnessMode = Settings.System.getInt(
                contentResolver,
                Settings.System.SCREEN_BRIGHTNESS_MODE
            )
        } catch (e: Settings.SettingNotFoundException) {
            e.printStackTrace()
        }

        setContent {
            FietslampieTheme {
                FietslampieScreen(
                    onToggleLight = { toggle ->
                        toggleEmergencyMode(toggle)
                    }
                )
            }
        }
    }

    private fun toggleEmergencyMode(enable: Boolean) {
        isLightOn = enable

        if (enable) {
            // Turn on flashlight
            turnOnFlashlight()

            // Set brightness to maximum
            val layoutParams = window.attributes
            layoutParams.screenBrightness = 1.0f
            window.attributes = layoutParams

            // Keep screen on
            window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        } else {
            // Turn off flashlight
            turnOffFlashlight()

            // Restore brightness to automatic
            val layoutParams = window.attributes
            layoutParams.screenBrightness = WindowManager.LayoutParams.BRIGHTNESS_OVERRIDE_NONE
            window.attributes = layoutParams

            // Remove keep screen on flag
            window.clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        }
    }

    private fun turnOnFlashlight() {
        try {
            val hasPermission = ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED
            Log.d(TAG, "Attempting to turn on flashlight. CameraId: $cameraId, HasPermission: $hasPermission")

            if (cameraId == null) {
                Log.e(TAG, "Cannot turn on flashlight: cameraId is null")
                Toast.makeText(this, getString(R.string.flashlight_not_available), Toast.LENGTH_SHORT).show()
                return
            }

            if (!hasPermission) {
                Log.e(TAG, "Cannot turn on flashlight: no camera permission")
                Toast.makeText(this, getString(R.string.permission_required), Toast.LENGTH_SHORT).show()
                requestPermissionLauncher.launch(Manifest.permission.CAMERA)
                return
            }

            cameraManager?.setTorchMode(cameraId!!, true)
            Log.d(TAG, "Flashlight turned ON successfully")
        } catch (e: CameraAccessException) {
            Log.e(TAG, "Failed to turn on flashlight", e)
            Toast.makeText(this, getString(R.string.flashlight_failed, e.message), Toast.LENGTH_LONG).show()
            e.printStackTrace()
        } catch (e: Exception) {
            Log.e(TAG, "Unexpected error turning on flashlight", e)
            Toast.makeText(this, getString(R.string.unexpected_error, e.message), Toast.LENGTH_LONG).show()
            e.printStackTrace()
        }
    }

    private fun turnOffFlashlight() {
        try {
            Log.d(TAG, "Attempting to turn off flashlight. CameraId: $cameraId")

            if (cameraId != null) {
                cameraManager?.setTorchMode(cameraId!!, false)
                Log.d(TAG, "Flashlight turned OFF successfully")
            } else {
                Log.w(TAG, "Cannot turn off flashlight: cameraId is null")
            }
        } catch (e: CameraAccessException) {
            Log.e(TAG, "Failed to turn off flashlight", e)
            e.printStackTrace()
        } catch (e: Exception) {
            Log.e(TAG, "Unexpected error turning off flashlight", e)
            e.printStackTrace()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        if (isLightOn) {
            turnOffFlashlight()
        }
    }

    override fun onPause() {
        super.onPause()
        if (isLightOn) {
            turnOffFlashlight()
        }
    }

    override fun onResume() {
        super.onResume()
        if (isLightOn) {
            turnOnFlashlight()
        }
    }
}

@Composable
fun FietslampieTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Color(0xFFE53935),
            background = Color.Black,
            surface = Color.Black
        ),
        content = content
    )
}

@Composable
fun FietslampieScreen(onToggleLight: (Boolean) -> Unit) {
    var isEmergencyMode by remember { mutableStateOf(false) }
    val context = androidx.compose.ui.platform.LocalContext.current

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(if (isEmergencyMode) Color(0xFFE53935) else Color.Black)
    ) {
        if (!isEmergencyMode) {
            // Normal mode - show instructions
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(60.dp))

                Text(
                    text = context.getString(R.string.app_title),
                    fontSize = 36.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(40.dp))

                Text(
                    text = context.getString(R.string.subtitle),
                    fontSize = 20.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFFE53935),
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = context.getString(R.string.description),
                    fontSize = 16.sp,
                    color = Color.White.copy(alpha = 0.8f),
                    textAlign = TextAlign.Center,
                    lineHeight = 24.sp
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Ko-fi support link
                Text(
                    text = context.getString(R.string.kofi_support),
                    fontSize = 14.sp,
                    color = Color(0xFFE53935).copy(alpha = 0.9f),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.clickable {
                        val intent = android.content.Intent(
                            android.content.Intent.ACTION_VIEW,
                            android.net.Uri.parse(context.getString(R.string.kofi_url))
                        )
                        context.startActivity(intent)
                    }
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Legal disclaimer link
                Text(
                    text = context.getString(R.string.legal_disclaimer),
                    fontSize = 12.sp,
                    color = Color.Yellow.copy(alpha = 0.85f),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.clickable {
                        val intent = android.content.Intent(
                            android.content.Intent.ACTION_VIEW,
                            android.net.Uri.parse(context.getString(R.string.legal_url))
                        )
                        context.startActivity(intent)
                    }
                )

                Spacer(modifier = Modifier.weight(1f))

                // Toggle button
                Button(
                    onClick = {
                        isEmergencyMode = true
                        onToggleLight(true)
                    },
                    modifier = Modifier
                        .size(120.dp)
                        .padding(bottom = 40.dp),
                    shape = CircleShape,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFE53935)
                    )
                ) {
                    Text(
                        text = context.getString(R.string.button_start),
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }
        } else {
            // Emergency mode - red screen with button to turn off
            val context = androidx.compose.ui.platform.LocalContext.current
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.BottomCenter
            ) {
                Button(
                    onClick = {
                        isEmergencyMode = false
                        onToggleLight(false)
                    },
                    modifier = Modifier
                        .size(120.dp)
                        .padding(bottom = 40.dp),
                    shape = CircleShape,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.White
                    )
                ) {
                    Text(
                        text = context.getString(R.string.button_stop),
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFE53935)
                    )
                }
            }
        }
    }
}
