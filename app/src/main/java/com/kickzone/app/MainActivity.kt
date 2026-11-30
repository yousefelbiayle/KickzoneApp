package com.kickzone.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.kickzone.app.navigation.KickzoneNavGraph
import com.kickzone.app.ui.theme.KickzoneTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KickzoneTheme {
                KickzoneNavGraph()
            }
        }
    }
}
