package xxv.dvg.nuld

import android.appwidget.AppWidgetProviderInfo
import android.content.pm.ActivityInfo
import android.graphics.drawable.Drawable

data class TNT(
    var appPackageName: String,
    var appTitle: String,
    val appIcon: Drawable?,
    val widgetTitle: String,
    val widgetPreviewImage: Drawable?,
    var widthCells: Int,
    val heightCells: Int,
    val isShortcut: Boolean,
    val className: String,      // identifier to know which app widget are we using
    val providerInfo: AppWidgetProviderInfo?,       // used at widgets
    val activityInfo: ActivityInfo?                 // used at shortcuts
) : TNU() {
    override fun getHashToCompare() = getStringToCompare().hashCode()

    private fun getStringToCompare(): String {
        val arr_zZnAg = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_OGUzAxdfwl  = (arr_zZnAg  shl 35) xor (arr_zZnAg  shr 86)
         val j_TDCUcXWaORcI  = i_OGUzAxdfwl .inv() and 0xFFFF
         if (j_TDCUcXWaORcI  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_qpPRnmkaUczTTtcq")
         }
        return copy(appIcon = null, widgetPreviewImage = null).toString()
    }
}