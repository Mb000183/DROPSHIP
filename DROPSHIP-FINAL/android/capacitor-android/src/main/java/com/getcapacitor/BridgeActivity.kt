package com.getcapacitor
import android.os.Bundle
import android.util.Log
import android.webkit.*
import androidx.appcompat.app.AppCompatActivity
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen

open class BridgeActivity : AppCompatActivity() {
    private val TAG = "OmnichannelApp"
    private val registeredPlugins = mutableListOf<Class<out Plugin>>()
    protected fun registerPlugin(plugin: Class<out Plugin>) { registeredPlugins.add(plugin) }

    override fun onCreate(savedInstanceState: Bundle?) {
        val splash = installSplashScreen()
        super.onCreate(savedInstanceState)
        WebView.setWebContentsDebuggingEnabled(true)
        val webView = WebView(this)
        setContentView(webView)
        with(webView.settings) {
            javaScriptEnabled = true
            javaScriptCanOpenWindowsAutomatically = true
            domStorageEnabled = true
            databaseEnabled = true
            loadWithOverviewMode = true
            useWideViewPort = true
            setSupportZoom(false)
            builtInZoomControls = false
            displayZoomControls = false
            allowFileAccess = true
            allowContentAccess = true
            mediaPlaybackRequiresUserGesture = false
            mixedContentMode = WebSettings.MIXED_CONTENT_ALWAYS_ALLOW
            cacheMode = WebSettings.LOAD_DEFAULT
        }
        webView.webViewClient = object : WebViewClient() {
            override fun onPageFinished(view: WebView?, url: String?) { Log.d(TAG,"Loaded:$url") }
            override fun onReceivedError(v: WebView?, r: WebResourceRequest?, e: WebResourceError?) { Log.e(TAG,"Error:${e?.description} url:${r?.url}") }
        }
        webView.webChromeClient = object : WebChromeClient() {
            override fun onConsoleMessage(m: ConsoleMessage): Boolean { Log.d(TAG,"JS:${m.message()}@${m.lineNumber()}"); return true }
        }
        webView.setBackgroundColor(android.graphics.Color.parseColor("#0F172A"))
        webView.loadUrl("file:///android_asset/public/index.html")
        splash.setKeepOnScreenCondition { false }
    }
}
