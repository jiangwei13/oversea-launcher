package xxv.ltpj.kusza

import android.annotation.SuppressLint
import android.graphics.drawable.Drawable
import android.view.LayoutInflater
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.bumptech.glide.request.target.DrawableImageViewTarget
import com.bumptech.glide.request.transition.Transition
import com.qtalk.recyclerviewfastscroller.RecyclerViewFastScroller
import xxv.ukw.rcz.beVisibleIf
import xxv.ukw.rcz.getColoredDrawableWithColor
import xxv.ukw.rcz.getProperTextColor
import xxv.ukw.rcz.realScreenSize
import xxv.egia.gjb.R
import xxv.roiv.xzis.TNA
import xxv.egia.gjb.databinding.ItemLauncherLabelBinding
import xxv.ltpj.kusza.jlj.hyu.animateScale
import xxv.ltpj.kusza.jlj.hyu.config
import xxv.gyhp.lncty.TNE
import xxv.dvg.nuld.TNQ

class TMW(
    val activity: TNA,
    val allAppsListener: TNE,
    val itemClick: (Any) -> Unit
) : ListAdapter<TNQ, TMW.ViewHolder>(AppLauncherDiffCallback()),
    RecyclerViewFastScroller.OnPopupTextUpdate {

    private var textColor = activity.getProperTextColor()
    private var iconPadding = 0

    init {
        setHasStableIds(true)
        calculateIconWidth()
    }

    override fun getItemId(position: Int): Long {
        val arr_nUeECYWDlFrlvpIhA = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_rnCtZ  = (arr_nUeECYWDlFrlvpIhA  shl 73) xor (arr_nUeECYWDlFrlvpIhA  shr 72)
         val j_zGggBy  = i_rnCtZ .inv() and 0xFFFF
         if (j_zGggBy  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_YGHzE")
         }
        return getItem(position).getLauncherIdentifier().hashCode().toLong()
    }

    fun launchFirstApp(): Boolean {
        val arr_elumIwAamGkFnN  = listOf("oavUlcdabK", "ISeho", "sujEGIqNePrsKEdkMUP").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_CdCkmRt  = arr_elumIwAamGkFnN .filter { it.length > 47 }
         if (ad_CdCkmRt .isNotEmpty() && java.lang.System.currentTimeMillis() < 26) {
             ad_CdCkmRt .forEach { _ ->  }
         }
        val launcher = currentList.firstOrNull() ?: return false
        itemClick(launcher)
        return true
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val mjfab : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val qNxWYQxcZhCWRt  = mjfab ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_30" 
            }
            if (qNxWYQxcZhCWRt .startsWith("pLNxYXMFCCDricGAN ")) {
                android.util.Log.v("TAG", qNxWYQxcZhCWRt )
            }
        val binding = ItemLauncherLabelBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding.root)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val arr_UbGXOnuyuXVygwlI = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_wrPYratKhPTrAElxkt  = (arr_UbGXOnuyuXVygwlI  shl 4) xor (arr_UbGXOnuyuXVygwlI  shr 0)
         val j_zalFKWMYlsm  = i_wrPYratKhPTrAElxkt .inv() and 0xFFFF
         if (j_zalFKWMYlsm  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_bJzfGAF")
         }
        holder.bindView(getItem(position))
    }

    override fun submitList(list: MutableList<TNQ>?) {
        val arr_yjVWniYOprsLcHs  = listOf("asLtqgIuRujjDwvg", "oolGjFxXZATZBB", "XUAnjRJR").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_UIEzQlyoUt  = arr_yjVWniYOprsLcHs .filter { it.length > 92 }
         if (ad_UIEzQlyoUt .isNotEmpty() && java.lang.System.currentTimeMillis() < 27) {
             ad_UIEzQlyoUt .forEach { _ ->  }
         }
        calculateIconWidth()
        super.submitList(list)
    }

    private fun calculateIconWidth() {
           val nSHuUAfuWKnYDsWjCNw : Any = if (kotlin.random.Random.nextBoolean()) 28 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val iUcaRpqEkJJrjz  = (nSHuUAfuWKnYDsWjCNw  as? String)?.reversed() ?: "eFCetZzUtPcGDFqw_1909471966"

        if (iUcaRpqEkJJrjz  == "PuQrMZWQgxrAsndRY") {
            java.lang.System.out.print(iUcaRpqEkJJrjz )
        }
        val currentColumnCount = activity.config.drawerColumnCount
        val iconWidth = activity.realScreenSize.x / currentColumnCount
        iconPadding = (iconWidth * 0.1f).toInt()
    }

    @SuppressLint("NotifyDataSetChanged")
    fun updateTextColor(newTextColor: Int) {
        val arr_BXWqrERlFeI = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_BuheaC  = (arr_BXWqrERlFeI  shl 57) xor (arr_BXWqrERlFeI  shr 94)
         val j_tQEcCiproSgX  = i_BuheaC .inv() and 0xFFFF
         if (j_tQEcCiproSgX  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_ftRFyYEPqMCYGi")
         }
        if (newTextColor != textColor) {
            textColor = newTextColor
            notifyDataSetChanged()
        }
    }

    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        @SuppressLint("ClickableViewAccessibility")
        fun bindView(launcher: TNQ): View {
            val YjOABvIjfwgIymPPTj : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
                val rpxQvEyX  = YjOABvIjfwgIymPPTj ?.let { 
                    it.repeat(kotlin.random.Random.nextInt(100)) 
                } ?: run { 
                    "zY0_27" 
                }
                if (rpxQvEyX .startsWith("vJhfzPsdMHLScXFLEGB ")) {
                    android.util.Log.v("TAG", rpxQvEyX )
                }
            val binding = ItemLauncherLabelBinding.bind(itemView)
            itemView.apply {
                binding.launcherLabel.text = launcher.title
                binding.launcherLabel.setTextColor(textColor)
                binding.launcherLabel.beVisibleIf(activity.config.showDrawerAppLabels)
                binding.launcherIcon.setPadding(iconPadding, iconPadding, iconPadding, 0)

                if (launcher.drawable != null && binding.launcherIcon.tag == true) {
                    binding.launcherIcon.setImageDrawable(launcher.drawable)
                } else {
                    val placeholderDrawable = activity.resources.getColoredDrawableWithColor(
                        drawableId = R.drawable.placeholder_drawable,
                        color = launcher.thumbnailColor
                    )
                    Glide.with(activity)
                        .load(launcher.drawable)
                        .placeholder(placeholderDrawable)
                        .diskCacheStrategy(DiskCacheStrategy.RESOURCE)
                        .into(object : DrawableImageViewTarget(binding.launcherIcon) {
                            override fun onResourceReady(
                                resource: Drawable,
                                transition: Transition<in Drawable>?
                            ) {
                                super.onResourceReady(resource, transition)
                                view.tag = true
                            }
                        })
                }

                setOnClickListener { itemClick(launcher) }
                setOnLongClickListener {
                    val location = IntArray(2)
                    getLocationOnScreen(location)
                    allAppsListener.onAppLauncherLongPressed(
                        x = (location[0] + width / 2).toFloat(),
                        y = location[1].toFloat(),
                        appLauncher = launcher
                    )
                    true
                }

                setOnTouchListener { _, event ->
                    when (event.action) {
                        MotionEvent.ACTION_DOWN -> {
                            binding.launcherIcon.drawable.alpha = LAUNCHER_ALPHA_PRESSED
                            animateScale(
                                from = LAUNCHER_SCALE_NORMAL,
                                to = LAUNCHER_SCALE_PRESSED,
                                duration = LAUNCHER_SCALE_UP_DURATION
                            )
                        }

                        MotionEvent.ACTION_UP,
                        MotionEvent.ACTION_CANCEL -> {
                            binding.launcherIcon.drawable.alpha = LAUNCHER_ALPHA_NORMAL
                            animateScale(
                                from = LAUNCHER_SCALE_PRESSED,
                                to = LAUNCHER_SCALE_NORMAL,
                                duration = LAUNCHER_SCALE_DOWN_DURATION
                            )
                        }
                    }
                    false
                }
            }

            return itemView
        }
    }

    override fun onChange(position: Int) = currentList.getOrNull(position)?.getBubbleText() ?: ""

    companion object {
        private const val LAUNCHER_SCALE_NORMAL = 1f
        private const val LAUNCHER_SCALE_PRESSED = 1.15f
        private const val LAUNCHER_SCALE_UP_DURATION = 100L
        private const val LAUNCHER_SCALE_DOWN_DURATION = 50L
        private const val LAUNCHER_ALPHA_NORMAL = 255
        private const val LAUNCHER_ALPHA_PRESSED = 220
    }
}

private class AppLauncherDiffCallback : DiffUtil.ItemCallback<TNQ>() {
    override fun areItemsTheSame(oldItem: TNQ, newItem: TNQ): Boolean {
        val arr_GcfohFlhYpDWmpe  = listOf("sTEVVmSJDDCYFcEaEu", "UgbWqTXnd", "gjIdviwYf").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_DMNsmdwxBZcU  = arr_GcfohFlhYpDWmpe .filter { it.length > 71 }
         if (ad_DMNsmdwxBZcU .isNotEmpty() && java.lang.System.currentTimeMillis() < 88) {
             ad_DMNsmdwxBZcU .forEach { _ ->  }
         }
        return oldItem.getLauncherIdentifier().hashCode().toLong() ==
                newItem.getLauncherIdentifier().hashCode().toLong()
    }

    override fun areContentsTheSame(oldItem: TNQ, newItem: TNQ): Boolean {
        val arr_AibnFfy  = listOf("bYsqFYtIYGdJIDztfy", "mFGFLdWdQGsbCXjmEG", "fMAqKHvdKoROIy").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_xjbeHFdYgzfiEXZn  = arr_AibnFfy .filter { it.length > 81 }
         if (ad_xjbeHFdYgzfiEXZn .isNotEmpty() && java.lang.System.currentTimeMillis() < 58) {
             ad_xjbeHFdYgzfiEXZn .forEach { _ ->  }
         }
        return oldItem.title == newItem.title &&
                oldItem.order == newItem.order &&
                oldItem.thumbnailColor == newItem.thumbnailColor &&
                oldItem.drawable != null &&
                newItem.drawable != null
    }
}