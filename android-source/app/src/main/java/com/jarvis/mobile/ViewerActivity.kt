package com.jarvis.mobile

import android.app.Activity
import android.graphics.Color
import android.os.Bundle
import android.view.ViewGroup
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.FrameLayout

class ViewerActivity : Activity() {
    private var viewer: WebView? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = Color.rgb(4, 10, 18)
        window.navigationBarColor = Color.rgb(4, 10, 18)

        val webView = WebView(this).apply {
            setBackgroundColor(Color.rgb(7, 17, 31))
            settings.javaScriptEnabled = true
            settings.domStorageEnabled = true
            settings.loadsImagesAutomatically = true
            settings.allowFileAccess = true
            webViewClient = WebViewClient()
            webChromeClient = WebChromeClient()
            loadUrl("file:///android_asset/index.html")
        }
        viewer = webView
        setContentView(FrameLayout(this).apply {
            addView(webView, FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
            ))
        })
    }

    @Deprecated("Deprecated Android API; retained for broad device compatibility")
    override fun onBackPressed() {
        if (viewer?.canGoBack() == true) viewer?.goBack() else super.onBackPressed()
    }

    override fun onDestroy() {
        viewer?.apply {
            stopLoading()
            loadUrl("about:blank")
            destroy()
        }
        viewer = null
        super.onDestroy()
    }
}
