package com.ram.google_ml_kit_demo

import android.util.Log
import androidx.annotation.OptIn
import androidx.camera.core.ExperimentalGetImage
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.ImageProxy
import com.google.mlkit.vision.barcode.BarcodeScanning
import com.google.mlkit.vision.common.InputImage

class LiveBarcodeAnalyzer(
    private val onBarcodeDetected: (String) -> Unit
) : ImageAnalysis.Analyzer {

    // Initializing the ML Kit Barcode Scanner
    private val scanner = BarcodeScanning.getClient()

    @OptIn(ExperimentalGetImage::class)
    override fun analyze(imageProxy: ImageProxy) {
        val mediaImage = imageProxy.image

        if (mediaImage != null) {
            // 1. Converting ImageProxy frame to ML Kit InputImage
            val image = InputImage.fromMediaImage(
                mediaImage,
                imageProxy.imageInfo.rotationDegrees
            )

            // 2. Passing the image directly to ML Kit for processing
            scanner.process(image)
                .addOnSuccessListener { barcodes ->
                    for (barcode in barcodes) {
                        Log.d("BARCODE", "analyze: ${barcode.displayValue}")
                        Log.d("BARCODE", "analyze: ${barcode.cornerPoints}")
                        Log.d("BARCODE", "analyze: ${barcode.contactInfo}")
                        Log.d("BARCODE", "analyze: ${barcode.geoPoint}")
                        Log.d("BARCODE", "analyze: ${barcode.boundingBox}")
                        barcode.rawValue?.let { value ->
                            onBarcodeDetected(value)
                        }
                    }
                }
                .addOnFailureListener { e ->
                    // Handle processing failures here gracefully
                }
                .addOnCompleteListener {
                    // 3. CRITICAL: Close the image proxy to clear the buffer
                    // If you forget this, the camera pipeline stalls forever.
                    imageProxy.close()
                }
        } else {
            imageProxy.close()
        }
    }
}