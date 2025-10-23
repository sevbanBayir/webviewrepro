package com.example.webviewrepro

import android.graphics.Bitmap
import android.view.ViewGroup
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView

@Composable
fun WebView(
    mimeTypeAndContent: WebViewContent,
    modifier: Modifier = Modifier,
    onPageStarted: (String?) -> Unit = {},
    onPageFinished: (String?) -> Unit = {},
    onScrollEnded: () -> Unit = {},
    javaScripEnabled: Boolean = false
) {
    AndroidView(
        modifier = modifier,
        factory = {
            WebView(it)
                .apply {
                    layoutParams = ViewGroup.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.MATCH_PARENT
                    )
                    webViewClient = object : WebViewClient() {
                        override fun onPageStarted(view: WebView?, url: String?, favicon: Bitmap?) {
                            super.onPageStarted(view, url, favicon)
                            onPageStarted(url)
                        }

                        override fun onPageFinished(view: WebView?, url: String?) {
                            super.onPageFinished(view, url)
                            onPageFinished(url)

                            view?.postDelayed({
                                val contentHeight = view.contentHeight
                                val webViewHeight = view.height

                                if (contentHeight * resources.displayMetrics.density <= webViewHeight * 1.1) {
                                    onScrollEnded()
                                }
                            }, 200)
                        }
                    }
                    setOnScrollChangeListener { view, scrollX, scrollY, oldScrollX, oldScrollY ->
                        val webView = this@apply
                        val contentHeight = webView.contentHeight * webView.scaleY
                        val total = contentHeight * resources.displayMetrics.density - view!!.height
                        val percent: Float = (webView.scrollY / (total - resources.displayMetrics.density)).coerceAtMost(1f)
                        if (percent > .95f) {
                            onScrollEnded()
                        }
                    }
                }
        },
        update = {
            it.settings.javaScriptEnabled = javaScripEnabled
            when (mimeTypeAndContent) {
                is WebViewContent.HTML -> {
                    it.loadDataWithBaseURL(
                        null,
                        mimeTypeAndContent.htmlContent,
                        mimeTypeAndContent.mimeType,
                        "utf-8",
                        null
                    )
                }

                is WebViewContent.URL -> {
                    it.loadUrl(mimeTypeAndContent.url)
                }
            }
        }
    )
}

sealed interface WebViewContent {
    data class HTML(
        val htmlContent: String,
        val mimeType: String = "text/html",
    ) : WebViewContent

    data class URL(
        val url: String
    ) : WebViewContent
}
