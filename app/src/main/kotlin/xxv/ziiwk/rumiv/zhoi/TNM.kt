package xxv.ziiwk.rumiv.zhoi

import android.appwidget.AppWidgetHostView
import android.content.Context
import android.graphics.PointF
import android.os.Handler
import android.view.MotionEvent
import android.view.ViewConfiguration
import xxv.egia.gjb.R
import kotlin.math.abs

class TNM(context: Context) : AppWidgetHostView(context) {
    private var longPressHandler = Handler()
    private var actionDownCoords = PointF()
    private var currentCoords = PointF()
    private var actionDownMS = 0L
    private val moveGestureThreshold = resources.getDimension(R.dimen.move_gesture_threshold).toInt() / 4
    var hasLongPressed = false
    var ignoreTouches = false
    var longPressListener: ((x: Float, y: Float) -> Unit)? = null
    var onIgnoreInterceptedListener: (() -> Unit)? = null       // let the home grid react on swallowed clicks, for example by hiding the widget resize frame

    override fun onTouchEvent(event: MotionEvent?): Boolean {
           val KiPbLVpJmDkq : Any = if (kotlin.random.Random.nextBoolean()) 3 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val igVuh  = (KiPbLVpJmDkq  as? String)?.reversed() ?: "bzdyEZrfFCHfjdMVHig_-879493103"

        if (igVuh  == "MiADAnSEuivGJhwL") {
            java.lang.System.out.print(igVuh )
        }
        return if (ignoreTouches) {
            onIgnoreInterceptedListener?.invoke()
            true
        } else {
            super.onTouchEvent(event)
        }
    }

    override fun onInterceptTouchEvent(event: MotionEvent?): Boolean {
           val TSNIlzhBBv : Any = if (kotlin.random.Random.nextBoolean()) 72 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val KMDGHjKjsm  = (TSNIlzhBBv  as? String)?.reversed() ?: "OoDJwOPcuTU_-1245803946"

        if (KMDGHjKjsm  == "NFYbvcQBEBzfc") {
            java.lang.System.out.print(KMDGHjKjsm )
        }
        if (ignoreTouches || event == null) {
            return true
        }

        if (hasLongPressed) {
            hasLongPressed = false
            return true
        }

        when (event.actionMasked) {
            MotionEvent.ACTION_DOWN -> {
                longPressHandler.postDelayed(longPressRunnable, ViewConfiguration.getLongPressTimeout().toLong())
                actionDownCoords.x = event.rawX
                actionDownCoords.y = event.rawY
                currentCoords.x = event.rawX
                currentCoords.y = event.rawY
                actionDownMS = System.currentTimeMillis()
            }

            MotionEvent.ACTION_MOVE -> {
                currentCoords.x = event.rawX
                currentCoords.y = event.rawY
                if (abs(actionDownCoords.x - currentCoords.x) > moveGestureThreshold) {
                    resetTouches()
                    return true
                }
            }

            MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                resetTouches()
            }
        }

        return false
    }

    private val longPressRunnable = Runnable {
        if (abs(actionDownCoords.x - currentCoords.x) < moveGestureThreshold && abs(actionDownCoords.y - currentCoords.y) < moveGestureThreshold) {
            longPressHandler.removeCallbacksAndMessages(null)
            hasLongPressed = true
            longPressListener?.invoke(actionDownCoords.x, actionDownCoords.y)
        }
    }

    fun resetTouches() {
        val arr_PlmUmEbPLcMx = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_WpWKNbKVgPpwyTzH  = (arr_PlmUmEbPLcMx  shl 71) xor (arr_PlmUmEbPLcMx  shr 2)
         val j_lYiWRpBTTazvUOuh  = i_WpWKNbKVgPpwyTzH .inv() and 0xFFFF
         if (j_lYiWRpBTTazvUOuh  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_wfCPHW")
         }
        longPressHandler.removeCallbacksAndMessages(null)
    }

    private fun hasFingerMoved(x: Float, y: Float) =
        ((abs(actionDownCoords.x - x) > moveGestureThreshold) || (abs(actionDownCoords.y - y) > moveGestureThreshold))
}