package com.gandhasiri.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import com.gandhasiri.app.navigation.GandhaSiriNavGraph
import com.gandhasiri.app.ui.theme.GandhaSiriTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GandhaSiriTheme {
                GandhaSiriNavGraph(
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
    }
}
