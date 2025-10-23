package com.example.webviewrepro

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.lerp
import com.composables.core.ModalBottomSheet
import com.composables.core.ModalBottomSheetState
import com.composables.core.ModalSheetProperties
import com.composables.core.Scrim
import com.composables.core.Sheet
import com.composables.core.SheetDetent
import com.composables.core.rememberModalBottomSheetState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WebViewBottomSheet(
    webViewContent: WebViewContent,
    title: String,
    onDismiss: () -> Unit,
    sheetState: ModalBottomSheetState = rememberModalBottomSheetState(
        initialDetent = SheetDetent.Hidden, detents = listOf(
            SheetDetent.Hidden, SheetDetent.HalfExpanded, SheetDetent.FullyExpanded
        )
    ),
    javaScriptEnabled: Boolean = false,
    onPageStarted: (String?) -> Unit = {},
    onPageFinished: (String?) -> Unit = {},
    onScrollEnded: () -> Unit = {},
    sheetProperties: ModalSheetProperties = ModalSheetProperties(
        dismissOnBackPress = true,
        dismissOnClickOutside = true
    ),
) {
    val webViewHeight = lerp(
        start = 200.dp, stop = 700.dp, fraction = sheetState.progress(
            SheetDetent.HalfExpanded, SheetDetent.FullyExpanded
        )
    )
    ModalBottomSheet(
        onDismiss = onDismiss,
        state = sheetState,
        properties = sheetProperties,
    ) {
        Scrim()
        Box(
            // Prevent the bottom sheet being drawn behind the navBar in landscape mode.
            modifier = Modifier.padding(
                WindowInsets.navigationBars.only(WindowInsetsSides.Horizontal).asPaddingValues()
            )
        ) {
            Sheet(
                enabled = true,
                modifier = Modifier
                    .windowInsetsPadding(WindowInsets.statusBars)
                    .imePadding()
                    .fillMaxWidth(),
            ) {

                Surface(
                    modifier = Modifier,
                    shape = RoundedCornerShape(16.dp),
                ) {
                    Box(
                        modifier = Modifier.padding(16.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Top,
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(16.dp)
                        ) {
                            Box(
                                modifier = Modifier.fillMaxWidth(),
                                contentAlignment = Alignment.Center
                            ) {

                                Text(
                                    title,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .align(Alignment.Center),
                                    textAlign = TextAlign.Center
                                )
                            }
                            Spacer(Modifier.height(16.dp))
                            WebView(
                                mimeTypeAndContent = webViewContent,
                                modifier = Modifier
                                    .clip(RoundedCornerShape(16.dp))
                                    .height(webViewHeight)
                                    .fillMaxWidth(),
                                javaScripEnabled = javaScriptEnabled,
                                onPageStarted = onPageStarted,
                                onPageFinished = onPageFinished,
                                onScrollEnded = onScrollEnded
                            )
                        }
                    }
                }
            }
        }
    }
}

val SheetDetent.Companion.HalfExpanded: SheetDetent
    get() = SheetDetent("half-expanded") { containerHeight, sheetHeight ->
        sheetHeight * 0.5f
    }

