package com.example.pockotlinsidiva

import android.os.Bundle
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    companion object {
        private const val urlWeb = "http://10.36.50.180/landing.html"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val jwtToken = "AuthTokenDummy123123123"

        val tokenTextView = findViewById<TextView>(R.id.tokenTextView)
        val openWebButton = findViewById<Button>(R.id.openWebButton)
        val webView = findViewById<WebView>(R.id.webView)

        tokenTextView.text = buildBearerToken(jwtToken)

        webView.settings.javaScriptEnabled = true
        webView.webViewClient = object : WebViewClient() {
            override fun onPageFinished(view: WebView?, url: String?) {
                super.onPageFinished(view, url)
                if (view != null) {
                    injectAuthToken(view, jwtToken)
                }
            }
        }

        openWebButton.setOnClickListener {
            webView.loadUrl(urlWeb)
        }

        webView.loadUrl(urlWeb)
    }

    private fun injectAuthToken(webView: WebView, jwtToken: String) {
        val bearerToken = buildBearerToken(jwtToken)
        val escapedToken = bearerToken
            .replace("\\", "\\\\")
            .replace("\"", "\\\"")
        webView.evaluateJavascript("window.AUTH_TOKEN = \"$escapedToken\";", null)
    }

    private fun buildBearerToken(jwtToken: String): String {
        return listOf("Bearer", jwtToken).joinToString(" ")
    }
}
