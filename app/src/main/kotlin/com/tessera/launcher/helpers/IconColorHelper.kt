package com.tessera.launcher.helpers

import android.graphics.Bitmap
import android.graphics.Color
import android.graphics.drawable.Drawable
import androidx.core.graphics.drawable.toBitmap

/**
 * 图标颜色计算工具类，抽离自 MainActivity。
 * 此类需从 BlackObfuscator 控制流混淆中排除，避免像素遍历循环的性能下降。
 */
object IconColorHelper {

    private const val COLOR_SAMPLE_SIZE = 24

    /**
     * 从 Drawable 计算平均颜色，用于应用列表占位符色块。
     * 使用小尺寸采样（24x24 = 576 像素）避免全分辨率遍历。
     */
    fun calculatePlaceholderColor(drawable: Drawable): Int {
        val bitmap = drawable.toBitmap(
            width = COLOR_SAMPLE_SIZE,
            height = COLOR_SAMPLE_SIZE,
            config = Bitmap.Config.ARGB_8888
        )
        return calculateAverageColor(bitmap)
    }

    // taken from https://gist.github.com/maxjvh/a6ab15cbba9c82a5065d
    private fun calculateAverageColor(bitmap: Bitmap): Int {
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
