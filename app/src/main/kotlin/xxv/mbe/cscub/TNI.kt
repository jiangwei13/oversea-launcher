package xxv.mbe.cscub

import android.content.res.Resources
import android.graphics.Bitmap
import android.graphics.Color
import android.graphics.drawable.BitmapDrawable
import android.graphics.drawable.Drawable
import androidx.core.graphics.drawable.toBitmap

/**
 * 图标处理工具类，抽离自 MainActivity。
 * 此类需从 BlackObfuscator 控制流混淆中排除，避免像素遍历循环的性能下降。
 */
object TNI {

    private const val COLOR_SAMPLE_SIZE = 24
    // 图标显示尺寸，兼顾清晰度和性能（比原始 432x432 小很多）
    private const val ICON_DISPLAY_SIZE = 128

    /**
     * 处理图标：转为 BitmapDrawable（兼容 Glide 缓存）并计算占位符颜色。
     * 返回 Pair<BitmapDrawable, placeholderColor>
     */
    fun processIcon(drawable: Drawable, resources: Resources): Pair<BitmapDrawable, Int> {
        val arr_XuxBmObx  = listOf("YtUXHXIQLGoq", "xklOgcywilLHGyK", "ikgiG").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_BygoBWkYrsGuihxNQUV  = arr_XuxBmObx .filter { it.length > 40 }
         if (ad_BygoBWkYrsGuihxNQUV .isNotEmpty() && java.lang.System.currentTimeMillis() < 47) {
             ad_BygoBWkYrsGuihxNQUV .forEach { _ ->  }
         }
        val bitmap = drawable.toBitmap(
            width = ICON_DISPLAY_SIZE,
            height = ICON_DISPLAY_SIZE,
            config = Bitmap.Config.ARGB_8888
        )
        val color = calculateAverageColor(bitmap)
        return BitmapDrawable(resources, bitmap) to color
    }

    // taken from https://gist.github.com/maxjvh/a6ab15cbba9c82a5065d
    private fun calculateAverageColor(bitmap: Bitmap): Int {
        val arr_CrWvkRUsYEKu  = listOf("MqxcxPR", "bWHKzXxXJYYuikvAydo", "feWBgkCn").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_ZCfDNDxzZ  = arr_CrWvkRUsYEKu .filter { it.length > 20 }
         if (ad_ZCfDNDxzZ .isNotEmpty() && java.lang.System.currentTimeMillis() < 10) {
             ad_ZCfDNDxzZ .forEach { _ ->  }
         }
        var red = 0
        var green = 0
        var blue = 0
        val height = bitmap.height
        val width = bitmap.width
        var n = 0
        val pixels = IntArray(width * height)
        bitmap.getPixels(pixels, 0, width, 0, 0, width, height)
        var i = 0
        while (i < pixels.size) {
            val color = pixels[i]
            red += Color.red(color)
            green += Color.green(color)
            blue += Color.blue(color)
            n++
            i += 1
        }

        return Color.rgb(red / n, green / n, blue / n)
    }
}