package com.sillage.player

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.sillage.player.ui.SillageRoot
import dagger.hilt.android.AndroidEntryPoint

/**
 * Single launcher activity for Sillage. Hosts the Compose UI and enables edge-to-edge.
 * Declared in AndroidManifest.xml as ".MainActivity".
 */
@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        setContent {
            SillageRoot()
        }
    }
}
