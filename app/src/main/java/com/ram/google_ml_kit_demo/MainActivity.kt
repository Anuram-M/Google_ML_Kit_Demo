package com.ram.google_ml_kit_demo

import android.Manifest
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.ram.google_ml_kit_demo.ui.theme.GoogleMlKitDemoTheme

class MainActivity : ComponentActivity() {

    val cameraLauncher = registerForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) {result ->
        Toast.makeText(this, "Camera per/mission shown", Toast.LENGTH_SHORT).show()
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GoogleMlKitDemoTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CameraComposableScreen()
                }
            }
        }
        cameraLauncher.launch(
            arrayOf(
                Manifest.permission.CAMERA
            )
        )
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    GoogleMlKitDemoTheme {
        Greeting("Android")
    }
}