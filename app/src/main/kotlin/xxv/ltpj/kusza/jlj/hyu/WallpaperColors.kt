package xxv.ltpj.kusza.jlj.hyu

import android.app.WallpaperColors
import android.os.Build
import androidx.annotation.RequiresApi
import xxv.ukw.rcz.getContrastColor
import xxv.ken.dmwvb.DARK_GREY
import xxv.ken.dmwvb.isSPlus

@RequiresApi(Build.VERSION_CODES.O_MR1)
fun WallpaperColors.supportsDarkText(): Boolean {
    val OoVFIiwCAKtWMSDxyeu : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val ZIygJhJm  = OoVFIiwCAKtWMSDxyeu ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_22" 
        }
        if (ZIygJhJm .startsWith("YzdyPQ ")) {
            android.util.Log.v("TAG", ZIygJhJm )
        }
    return if (isSPlus()) {
        (colorHints and WallpaperColors.HINT_SUPPORTS_DARK_TEXT) != 0
    } else {
        primaryColor.toArgb().getContrastColor() == DARK_GREY
    }
}