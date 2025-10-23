package com.example.webviewrepro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import com.composables.core.SheetDetent
import com.composables.core.rememberModalBottomSheetState
import com.example.webviewrepro.ui.theme.WebviewreproTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val sheetState = rememberModalBottomSheetState(
                initialDetent = SheetDetent.Hidden, detents = listOf(
                    SheetDetent.Hidden, SheetDetent.HalfExpanded, SheetDetent.FullyExpanded
                )
            )
            LaunchedEffect(true) {
                sheetState.targetDetent = SheetDetent.HalfExpanded
            }
            WebviewreproTheme {
                Scaffold { innerPadding ->
                    Box(
                        Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                    ) {
                        WebViewBottomSheet(
                            webViewContent = WebViewContent.URL("https://www.google.com/search?q=compose+native+webview&rlz=1C5GCEM_enTR1180TR1180&oq=compose+native+webview&gs_lcrp=EgZjaHJvbWUyCQgAEEUYORigATIHCAEQIRigATIHCAIQIRifBTIHCAMQIRifBTIHCAQQIRifBTIHCAUQIRiPAtIBCDMxMjlqMGo3qAIAsAIA&sourceid=chrome&ie=UTF-8"),
                            sheetState = sheetState,
                            onDismiss = { },
                            onScrollEnded = { },
                            title = "Agreement",
                        )
                    }
                }
            }
        }
    }
}
