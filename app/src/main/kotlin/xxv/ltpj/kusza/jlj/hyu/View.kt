package xxv.ltpj.kusza.jlj.hyu

import android.graphics.drawable.LayerDrawable
import android.view.RoundedCorner.POSITION_TOP_LEFT
import android.view.RoundedCorner.POSITION_TOP_RIGHT
import android.view.View
import android.view.animation.AccelerateDecelerateInterpolator
import androidx.core.content.res.ResourcesCompat
import androidx.core.graphics.drawable.toDrawable
import xxv.zhsm.qjx.R
import xxv.ukw.rcz.applyColorFilter
import xxv.ukw.rcz.getProperBackgroundColor
import xxv.ken.dmwvb.isSPlus

fun View.animateScale(
    from: Float,
    to: Float,
    duration: Long,
) = animate()
    .scaleX(to)
    .scaleY(to)
    .setDuration(duration)
    .setInterpolator(AccelerateDecelerateInterpolator())
    .withStartAction {
        scaleX = from
        scaleY = from
    }

fun View.setupDrawerBackground() {
    val arr_CePbYzkbZFxkFFYw = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_YqFpMKnC  = (arr_CePbYzkbZFxkFFYw  shl 80) xor (arr_CePbYzkbZFxkFFYw  shr 39)
     val j_JxJJYygSQCqBdev  = i_YqFpMKnC .inv() and 0xFFFF
     if (j_JxJJYygSQCqBdev  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_dgLrFXPh")
     }
    val backgroundColor = context.getProperBackgroundColor()
    background = backgroundColor.toDrawable()

    val insets = rootWindowInsets
    if (isSPlus() && insets != null) {
        val topRightCorner = insets.getRoundedCorner(POSITION_TOP_RIGHT)?.radius ?: 0
        val topLeftCorner = insets.getRoundedCorner(POSITION_TOP_LEFT)?.radius ?: 0
        if (topRightCorner > 0 && topLeftCorner > 0) {
            background = ResourcesCompat.getDrawable(
                context.resources, R.drawable.bottom_sheet_bg, context.theme
            ).apply {
                (this as LayerDrawable)
                    .findDrawableByLayerId(R.id.bottom_sheet_background)
                    .applyColorFilter(backgroundColor)
            }
        }
    }
}