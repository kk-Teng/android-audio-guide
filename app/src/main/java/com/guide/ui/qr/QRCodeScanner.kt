package com.guide.ui.qr

import android.util.Size
import androidx.annotation.OptIn
import androidx.camera.core.CameraSelector
import androidx.camera.core.ExperimentalGetImage
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.Preview
import androidx.camera.core.resolutionselector.ResolutionSelector
import androidx.camera.core.resolutionselector.ResolutionStrategy
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.google.mlkit.vision.barcode.BarcodeScanning
import com.google.mlkit.vision.common.InputImage

@OptIn(ExperimentalGetImage::class)
@Composable
fun QRCodeScanner(
    modifier: Modifier = Modifier,
    onQRCodeScanned: (String) -> Unit,
    onQRCodeScannedFailure: () -> Unit
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val screenSize = Size(1280, 720)
    val cameraProviderFuture = remember { ProcessCameraProvider.getInstance(context) }
    val resolutionSelector = ResolutionSelector.Builder().setResolutionStrategy(
        ResolutionStrategy(screenSize, ResolutionStrategy.FALLBACK_RULE_NONE)
    ).build()
    val barcodeScanner by remember { mutableStateOf(BarcodeScanning.getClient()) }
    AndroidView(
        factory = { context ->
            val previewView = PreviewView(context)
            cameraProviderFuture.addListener({
                val cameraProvider = cameraProviderFuture.get()
                // set
                val preview = Preview.Builder().setResolutionSelector(resolutionSelector)
                    .build()
                    .also {
                        it.surfaceProvider = previewView.surfaceProvider
                    }
                val imageAnalyzer = ImageAnalysis.Builder()
                    .setBackpressureStrategy(ImageAnalysis.STRATEGY_KEEP_ONLY_LATEST)
                    .build()
                    .also {
                        it.setAnalyzer(
                            ContextCompat.getMainExecutor(context)
                        ) { imageProxy ->
                            val mediaImage = imageProxy.image
                            if (mediaImage != null) {
                                val image = InputImage.fromMediaImage(
                                    mediaImage,
                                    imageProxy.imageInfo.rotationDegrees
                                )
                                barcodeScanner.process(image)
                                    .addOnFailureListener { onQRCodeScannedFailure() }
                                    .addOnSuccessListener { barcodes ->
                                        val result =
                                            barcodes.find { it.displayValue != null }?.displayValue
                                                ?: ""
                                        if (result.isBlank() || result.isEmpty())
                                            return@addOnSuccessListener
                                        onQRCodeScanned(
                                            result
                                        )
                                    }
                                    .addOnCompleteListener { imageProxy.close() }
                            }
                        }
                    }
                val cameraSelector = CameraSelector.Builder()
                    .requireLensFacing(CameraSelector.LENS_FACING_BACK)
                    .build()
                cameraProvider.bindToLifecycle(
                    lifecycleOwner, cameraSelector, imageAnalyzer, preview
                )
            }, ContextCompat.getMainExecutor(context))
            previewView
        },
        modifier = modifier
    )

}