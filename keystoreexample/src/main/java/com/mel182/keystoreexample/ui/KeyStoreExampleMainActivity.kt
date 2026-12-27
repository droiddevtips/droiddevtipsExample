package com.mel182.keystoreexample.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.droiddevtips.appwindowsizeandorientationdetector.Device
import com.droiddevtips.appwindowsizeandorientationdetector.deviceDetectorCurrentWindowSize
import com.droiddevtips.typography.DroidDevTipsTheme
import com.mel182.keystoreexample.data.KeyStoreExample
import com.mel182.keystoreexample.ui.mobile.MobileView
import com.mel182.keystoreexample.ui.tablet.TabletView

class KeyStoreExampleMainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DroidDevTipsTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CryptoExampleMainView(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
private fun CryptoExampleMainView(modifier: Modifier = Modifier) {

    val windowSize = deviceDetectorCurrentWindowSize()
    val items: List<KeyStoreExample> =
        KeyStoreExample::class.sealedSubclasses.mapNotNull { it.objectInstance }
            .sortedBy { it.order }

    when (windowSize.device) {

        Device.Mobile -> MobileView(items = items, modifier = modifier)

        Device.Tablet -> TabletView(
            items = items,
            modifier = modifier
        )
    }
}