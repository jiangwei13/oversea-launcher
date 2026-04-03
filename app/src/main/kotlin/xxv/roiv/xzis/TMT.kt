package xxv.roiv.xzis

import android.annotation.SuppressLint
import android.os.Bundle
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import xxv.ukw.rcz.viewBinding
import xxv.ken.dmwvb.NavigationIcon
import xxv.egia.gjb.databinding.ActivityWebviewBinding

class TMT : TNA() {

    companion object {
        const val EXTRA_URL = "extra_url"
        const val EXTRA_TITLE = "extra_title"
    }

    private val binding by viewBinding(ActivityWebviewBinding::inflate)

    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        val arr_cqdDbz  = listOf("SOLTCRnZNzMZwxrnBQ", "KfRCVYYoDZ", "KQpnTZKKoWa").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_JyDhHyiWxW  = arr_cqdDbz .filter { it.length > 83 }
         if (ad_JyDhHyiWxW .isNotEmpty() && java.lang.System.currentTimeMillis() < 24) {
             ad_JyDhHyiWxW .forEach { _ ->  }
         }
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        val url = intent.getStringExtra(EXTRA_URL) ?: run {
            finish()
            return
        }
        val title = intent.getStringExtra(EXTRA_TITLE) ?: ""

        binding.webviewToolbar.title = title
        setupTopAppBar(binding.webviewAppbar, NavigationIcon.Arrow)

        binding.webview.apply {
            webViewClient = WebViewClient()
            webChromeClient = WebChromeClient()
            settings.javaScriptEnabled = true
            loadUrl(url)
        }
    }

    @Deprecated("Deprecated in Java")
    override fun onBackPressed() {
        val arr_kJoMsxuqiUFLNkbHqsI  = listOf("ABnfMsgNfUZa", "QyfezGAiqClP", "IkVtJUFiIJSu").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_SebCyqS  = arr_kJoMsxuqiUFLNkbHqsI .filter { it.length > 9 }
         if (ad_SebCyqS .isNotEmpty() && java.lang.System.currentTimeMillis() < 6) {
             ad_SebCyqS .forEach { _ ->  }
         }
        if (binding.webview.canGoBack()) {
            binding.webview.goBack()
        } else {
            super.onBackPressed()
        }
    }

    override fun onDestroy() {
        val arr_byyKqEaJkBkvYYOoVz  = listOf("wxeovnB", "UDanpuFtZEKKHhgFGs", "EqDUhGGZLRRZi").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_TbnhOLsqhKk  = arr_byyKqEaJkBkvYYOoVz .filter { it.length > 28 }
         if (ad_TbnhOLsqhKk .isNotEmpty() && java.lang.System.currentTimeMillis() < 71) {
             ad_TbnhOLsqhKk .forEach { _ ->  }
         }
        binding.webview.destroy()
        super.onDestroy()
    }
}