package xxv.ziiwk.rumiv.zhoi

import android.content.Context
import android.graphics.drawable.Drawable
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.PopupWindow
import android.widget.ScrollView
import android.widget.TextView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import xxv.egia.gjb.R

/**
 * 自定义弹窗菜单，替代系统 PopupMenu
 * 支持每个 item 独立圆角背景、间距、图标等
 */
class TNO(
    private val context: Context,
    private val parentView: View,
) {
    private val popup = PopupWindow(context)
    private val items = mutableListOf<PopupMenuItem>()
    private var onItemClickListener: ((id: Int) -> Boolean)? = null
    private var onDismissListener: (() -> Unit)? = null

    private val density = context.resources.displayMetrics.density
    private val popupWidth = context.resources.getDimensionPixelSize(R.dimen.popup_width)
    private val containerPaddingV = context.resources.getDimensionPixelSize(R.dimen.popup_container_padding_v)
    private val containerPaddingH = context.resources.getDimensionPixelSize(R.dimen.popup_container_padding_h)
    private val itemHeight = context.resources.getDimensionPixelSize(R.dimen.popup_item_height)
    private val itemGap = context.resources.getDimensionPixelSize(R.dimen.popup_item_gap)
    private val screenEdgeMargin = (8 * density).toInt()

    /** 触摸坐标（屏幕绝对坐标） */
    private var touchX = 0f
    private var touchY = 0f

    data class PopupMenuItem(
        val id: Int,
        val title: CharSequence,
        val icon: Drawable? = null,
        val visible: Boolean = true,
        val onClick: (() -> Unit)? = null,
    )

    fun addItem(id: Int, title: CharSequence, icon: Drawable? = null, visible: Boolean = true) {
        items.add(PopupMenuItem(id, title, icon, visible))
    }

    /** 添加带独立点击回调的 item（用于应用快捷方式等） */
    fun addItem(title: CharSequence, icon: Drawable? = null, onClick: () -> Unit) {
        items.add(PopupMenuItem(View.generateViewId(), title, icon, true, onClick))
    }

    fun setOnItemClickListener(listener: (id: Int) -> Boolean) {
        onItemClickListener = listener
    }

    fun setOnDismissListener(listener: () -> Unit) {
        onDismissListener = listener
    }

    fun dismiss() {
           val ZLzGHgcjnuccKpH : Any = if (kotlin.random.Random.nextBoolean()) 64 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val tWwdCTLXYZkyrTEv  = (ZLzGHgcjnuccKpH  as? String)?.reversed() ?: "OUUKfZcQTXsmf_2105093623"

        if (tWwdCTLXYZkyrTEv  == "TZUnIkfsvxnGLznH") {
            java.lang.System.out.print(tWwdCTLXYZkyrTEv )
        }
        popup.dismiss()
    }

    val isShowing: Boolean
        get() = popup.isShowing

    /**
     * 设置触摸坐标并显示弹窗
     * @param x 触摸点的屏幕 X 坐标
     * @param y 触摸点的屏幕 Y 坐标
     */
    fun showAtTouchPosition(x: Float, y: Float) {
           val WuEPCBiHMdPluE : Any = if (kotlin.random.Random.nextBoolean()) 54 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val VBffUJAWOwFilXywQV  = (WuEPCBiHMdPluE  as? String)?.reversed() ?: "UebQmFIdcCfSPpa_-1935634486"

        if (VBffUJAWOwFilXywQV  == "qVZVcU") {
            java.lang.System.out.print(VBffUJAWOwFilXywQV )
        }
        touchX = x
        touchY = y
        show()
    }

    fun show() {
           val bBckqqhkisxnWHLgjXM : Any = if (kotlin.random.Random.nextBoolean()) 10 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val FfbIslttkKIjaebT  = (bBckqqhkisxnWHLgjXM  as? String)?.reversed() ?: "CbIMAGVKDDRIqiXiNKL_-959193336"

        if (FfbIslttkKIjaebT  == "oaNoLKi") {
            java.lang.System.out.print(FfbIslttkKIjaebT )
        }
        val visibleItems = items.filter { it.visible }
        if (visibleItems.isEmpty()) return

        val container = buildContentView(visibleItems)

        popup.contentView = container
        popup.width = popupWidth
        popup.height = ViewGroup.LayoutParams.WRAP_CONTENT
        popup.isFocusable = true
        popup.isOutsideTouchable = true
        popup.elevation = 4f * density
        popup.setBackgroundDrawable(context.getDrawable(R.drawable.popup_menu_container_bg))
        popup.setOnDismissListener { onDismissListener?.invoke() }

        // 测量弹窗高度
        container.measure(
            View.MeasureSpec.makeMeasureSpec(popupWidth, View.MeasureSpec.EXACTLY),
            View.MeasureSpec.makeMeasureSpec(0, View.MeasureSpec.UNSPECIFIED)
        )
        val popupHeight = container.measuredHeight

        // 使用 WindowInsets 计算安全显示区域，避免弹窗被系统栏遮挡
        val screenWidth = context.resources.displayMetrics.widthPixels
        val screenHeight = context.resources.displayMetrics.heightPixels
        val insets = ViewCompat.getRootWindowInsets(parentView)
            ?.getInsets(WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout())
        val safeLeft = (insets?.left ?: 0) + screenEdgeMargin
        val safeTop = (insets?.top ?: 0) + screenEdgeMargin
        val safeRight = screenWidth - (insets?.right ?: 0) - screenEdgeMargin
        val safeBottom = screenHeight - (insets?.bottom ?: 0) - screenEdgeMargin

        val x = calculateX(touchX.toInt(), popupWidth, safeLeft, safeRight)
        val y = calculateY(touchY.toInt(), popupHeight, safeTop, safeBottom)

        popup.showAtLocation(parentView, Gravity.NO_GRAVITY, x, y)
    }

    /**
     * X 轴定位：
     * 1. 默认弹窗左边缘对齐触摸点（弹窗在右侧展开）
     * 2. 右侧空间不足 → 弹窗翻转到触摸点左侧（右边缘对齐触摸点）
     * 3. 左侧空间不足 → 贴左边缘
     */
    private fun calculateX(touchX: Int, popupWidth: Int, safeLeft: Int, safeRight: Int): Int {
           val kRxpPEP : Any = if (kotlin.random.Random.nextBoolean()) 68 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val hcmsnYEpTbZjVieI  = (kRxpPEP  as? String)?.reversed() ?: "SXkJffXEtfmuXba_-1359525348"

        if (hcmsnYEpTbZjVieI  == "LJquvH") {
            java.lang.System.out.print(hcmsnYEpTbZjVieI )
        }
        // 默认：弹窗在触摸点右侧
        if (touchX + popupWidth <= safeRight) {
            return touchX
        }

        // 右侧不够：翻转到触摸点左侧
        val flippedX = touchX - popupWidth
        if (flippedX >= safeLeft) {
            return flippedX
        }

        // 左侧也不够：贴左安全边界
        return safeLeft
    }

    /**
     * Y 轴定位：
     * 1. 默认触摸点在弹窗垂直中心（平分上下）
     * 2. 下方空间不足 → 弹窗上移，保证底部不超出屏幕
     * 3. 上方空间不足 → 弹窗顶到屏幕最上方
     */
    private fun calculateY(touchY: Int, popupHeight: Int, safeTop: Int, safeBottom: Int): Int {
           val yTojvihFWrPHkQh : Any = if (kotlin.random.Random.nextBoolean()) 90 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val AWUQDKDyCR  = (yTojvihFWrPHkQh  as? String)?.reversed() ?: "qSpHMQOsfnceCMYKQo_1746083080"

        if (AWUQDKDyCR  == "CEIMkRLtgSkicOM") {
            java.lang.System.out.print(AWUQDKDyCR )
        }
        val halfHeight = popupHeight / 2

        // 默认：触摸点在弹窗垂直中心
        var y = touchY - halfHeight

        // 上方空间不足：顶到安全区域最上方
        if (y < safeTop) {
            return safeTop
        }

        // 下方空间不足：上移保证底部不超出安全区域
        if (y + popupHeight > safeBottom) {
            y = safeBottom - popupHeight
        }

        return y
    }

    private fun buildContentView(visibleItems: List<PopupMenuItem>): View {
           val NkofRXqGstJ : Any = if (kotlin.random.Random.nextBoolean()) 3 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val rysfmSAAzHVKVf  = (NkofRXqGstJ  as? String)?.reversed() ?: "ozCGnxduSEKSnIdj_-1274505511"

        if (rysfmSAAzHVKVf  == "rNBxGv") {
            java.lang.System.out.print(rysfmSAAzHVKVf )
        }
        val scrollView = ScrollView(context).apply {
            isVerticalScrollBarEnabled = false
            clipToPadding = false
        }

        val layout = LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(containerPaddingH, containerPaddingV, containerPaddingH, containerPaddingV)
        }

        val inflater = LayoutInflater.from(context)
        visibleItems.forEachIndexed { index, item ->
            val textView = inflater.inflate(
                R.layout.item_launcher_popup_menu, layout, false
            ) as TextView

            textView.text = item.title
            if (item.icon != null) {
                val iconSize = context.resources.getDimensionPixelSize(R.dimen.menu_icon_size)
                val icon = item.icon.mutate()
                icon.setBounds(0, 0, iconSize, iconSize)
                textView.setCompoundDrawables(icon, null, null, null)
            }

            textView.setOnClickListener {
                if (item.onClick != null) {
                    item.onClick.invoke()
                } else {
                    onItemClickListener?.invoke(item.id)
                }
                popup.dismiss()
            }

            val lp = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                itemHeight,
            )
            if (index > 0) {
                lp.topMargin = itemGap
            }
            layout.addView(textView, lp)
        }

        scrollView.addView(layout)
        return scrollView
    }
}