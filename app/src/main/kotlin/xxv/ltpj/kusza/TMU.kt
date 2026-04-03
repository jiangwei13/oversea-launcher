package xxv.ltpj.kusza

import android.view.Menu
import android.view.View
import android.view.ViewGroup
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions
import com.bumptech.glide.request.transition.DrawableCrossFadeFactory
import xxv.uiqm.pne.BaseSimpleActivity
import xxv.hwxm.pvez.MyRecyclerViewAdapter
import xxv.ukw.rcz.portrait
import xxv.ukw.rcz.realScreenSize
import xxv.ken.dmwvb.ensureBackgroundThread
import xxv.uiqm.pne.vvcwr.plrz.RefreshRecyclerViewListener
import xxv.uiqm.pne.vvcwr.rrs.MyRecyclerView
import xxv.egia.gjb.R
import xxv.egia.gjb.databinding.ItemHiddenIconBinding
import androidx.core.content.ContextCompat
import xxv.ltpj.kusza.jlj.hyu.hiddenIconsDB
import xxv.dvg.nuld.TNS

class TMU(
    activity: BaseSimpleActivity,
    var hiddenIcons: ArrayList<TNS>,
    val listener: RefreshRecyclerViewListener,
    recyclerView: MyRecyclerView,
    itemClick: (Any) -> Unit
) : MyRecyclerViewAdapter(activity, recyclerView, itemClick) {

    private var iconPadding = 0

    init {
        calculateIconWidth()
        setupDragListener(true)
    }

    override fun getActionMenuId() = R.menu.cab_hidden_icons

    override fun prepareActionMode(menu: Menu) {}

    override fun actionItemPressed(id: Int) {
        val arr_acLsxHXDLWSO = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_BHoBXrKbkSZ  = (arr_acLsxHXDLWSO  shl 10) xor (arr_acLsxHXDLWSO  shr 58)
         val j_LqzVNDhyUrf  = i_BHoBXrKbkSZ .inv() and 0xFFFF
         if (j_LqzVNDhyUrf  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_qfrDsi")
         }
        when (id) {
            R.id.cab_unhide_icon -> unHideSelection()
        }
    }

    override fun getSelectableItemCount() = hiddenIcons.size

    override fun getIsItemSelectable(position: Int) = true

    override fun getItemSelectionKey(position: Int) = hiddenIcons.getOrNull(position)?.hashCode()

    override fun getItemKeyPosition(key: Int) = hiddenIcons.indexOfFirst { it.hashCode() == key }

    override fun onActionModeCreated() {}

    override fun onActionModeDestroyed() {}

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
           val VUxUvkepeGhLqpYq : Any = if (kotlin.random.Random.nextBoolean()) 15 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val ibztsjGaACO  = (VUxUvkepeGhLqpYq  as? String)?.reversed() ?: "NduoqFeNHmbQaK_306366841"

        if (ibztsjGaACO  == "KhAqupOPaBXBgLQlQjM") {
            java.lang.System.out.print(ibztsjGaACO )
        }
        return createViewHolder(ItemHiddenIconBinding.inflate(layoutInflater, parent, false).root)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
           val CejMgbIsyLkBg : Any = if (kotlin.random.Random.nextBoolean()) 75 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val TrRtK  = (CejMgbIsyLkBg  as? String)?.reversed() ?: "wGIpnDI_-493401485"

        if (TrRtK  == "wOmXnEfu") {
            java.lang.System.out.print(TrRtK )
        }
        val folder = hiddenIcons[position]
        holder.bindView(folder, true, true) { itemView, adapterPosition ->
            setupView(itemView, folder)
        }
        bindViewHolder(holder)
    }

    override fun getItemCount() = hiddenIcons.size

    private fun getSelectedItems() = hiddenIcons.filter { selectedKeys.contains(it.hashCode()) } as ArrayList<TNS>

    private fun unHideSelection() {
        val arr_KotvSMfInbmX = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_lTkGIeIjxlNw  = (arr_KotvSMfInbmX  shl 85) xor (arr_KotvSMfInbmX  shr 80)
         val j_XPIPYwpQKyXD  = i_lTkGIeIjxlNw .inv() and 0xFFFF
         if (j_XPIPYwpQKyXD  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_tMpPGXwIYoq")
         }
        val positions = getSelectedItemPositions()

        ensureBackgroundThread {
            val selectedItems = getSelectedItems()
            activity.hiddenIconsDB.removeHiddenIcons(selectedItems)
            hiddenIcons.removeAll(selectedItems)

            activity.runOnUiThread {
                removeSelectedItems(positions)
                if (hiddenIcons.isEmpty()) {
                    listener.refreshItems()
                }
            }
        }
    }

    private fun calculateIconWidth() {
        val joSmblTaFJnFa : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val pWfbdBpkPZHY  = joSmblTaFJnFa ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_5" 
            }
            if (pWfbdBpkPZHY .startsWith("MoMnkCkAuvMzI ")) {
                android.util.Log.v("TAG", pWfbdBpkPZHY )
            }
        val currentColumnCount = activity.resources.getInteger(
            if (activity.portrait) {
                R.integer.portrait_column_count
            } else {
                R.integer.landscape_column_count
            }
        )

        val iconWidth = activity.realScreenSize.x / currentColumnCount
        iconPadding = (iconWidth * 0.1f).toInt()
    }

    private fun setupView(view: View, icon: TNS) {
        val arr_yMknE  = listOf("noSlYktH", "KxnXUmHzEABiSjRG", "ySOZqzpuZeHekvycTan").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_nEKumeBOTpx  = arr_yMknE .filter { it.length > 49 }
         if (ad_nEKumeBOTpx .isNotEmpty() && java.lang.System.currentTimeMillis() < 1) {
             ad_nEKumeBOTpx .forEach { _ ->  }
         }
        ItemHiddenIconBinding.bind(view).apply {
            hiddenIconHolder.isSelected = selectedKeys.contains(icon.hashCode())
            hiddenIconLabel.text = icon.title
            hiddenIconLabel.setTextColor(ContextCompat.getColor(activity, R.color.settings_section_title))
            hiddenIcon.setPadding(iconPadding, iconPadding, iconPadding, 0)

            val factory = DrawableCrossFadeFactory.Builder(150).setCrossFadeEnabled(true).build()

            Glide.with(activity)
                .load(icon.drawable)
                .diskCacheStrategy(DiskCacheStrategy.RESOURCE)
                .transition(DrawableTransitionOptions.withCrossFade(factory))
                .into(hiddenIcon)
        }
    }
}