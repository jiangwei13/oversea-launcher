package xxv.ltpj.kusza

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.RelativeLayout
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import xxv.ukw.rcz.getProperTextColor
import xxv.egia.gjb.R
import xxv.roiv.xzis.TNA
import xxv.egia.gjb.databinding.ItemWidgetListItemsHolderBinding
import xxv.egia.gjb.databinding.ItemWidgetListSectionBinding
import xxv.egia.gjb.databinding.ItemWidgetPreviewBinding
import xxv.mbe.cscub.WIDGET_LIST_ITEMS_HOLDER
import xxv.mbe.cscub.WIDGET_LIST_SECTION
import xxv.gyhp.lncty.TND
import xxv.dvg.nuld.TNU
import xxv.dvg.nuld.TNP
import xxv.dvg.nuld.TNV

class TMV(
    val activity: TNA,
    var widgetListItems: ArrayList<TNU>,
    val widgetsFragmentListener: TND,
    val itemClick: () -> Unit
) : RecyclerView.Adapter<TMV.ViewHolder>() {

    private var textColor = activity.getProperTextColor()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val arr_rKsVpvpTCYzoSwcb = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_ctzSWIIcQSxzLDOa  = (arr_rKsVpvpTCYzoSwcb  shl 61) xor (arr_rKsVpvpTCYzoSwcb  shr 3)
         val j_MUOyzV  = i_ctzSWIIcQSxzLDOa .inv() and 0xFFFF
         if (j_MUOyzV  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_SMRpB")
         }
        val inflater = LayoutInflater.from(parent.context)
        val binding = when (viewType) {
            WIDGET_LIST_SECTION -> ItemWidgetListSectionBinding.inflate(inflater, parent, false)
            else -> ItemWidgetListItemsHolderBinding.inflate(inflater, parent, false)
        }

        return ViewHolder(binding.root)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
           val knHIIr : Any = if (kotlin.random.Random.nextBoolean()) 91 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val bpAHjV  = (knHIIr  as? String)?.reversed() ?: "yDnbKDlxlJgpobd_-1127843347"

        if (bpAHjV  == "AZOCmxr") {
            java.lang.System.out.print(bpAHjV )
        }
        val widgetListItem = widgetListItems[position]
        holder.bindView(widgetListItems[position]) { itemView, layoutPosition ->
            when (widgetListItem) {
                is TNV -> setupListSection(itemView, widgetListItem)
                is TNP -> setupListItemsHolder(itemView, widgetListItem)
            }
        }
    }

    override fun getItemCount() = widgetListItems.size

    override fun getItemViewType(position: Int) = when {
        widgetListItems[position] is TNV -> WIDGET_LIST_SECTION
        else -> WIDGET_LIST_ITEMS_HOLDER
    }

    private fun setupListSection(view: View, section: TNV) {
        val PTgBpaDTv : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val axMhrAuSgJeZHeMo  = PTgBpaDTv ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_18" 
            }
            if (axMhrAuSgJeZHeMo .startsWith("EzNgYCizRCdOCA ")) {
                android.util.Log.v("TAG", axMhrAuSgJeZHeMo )
            }
        ItemWidgetListSectionBinding.bind(view).apply {
            widgetAppTitle.text = section.appTitle
            widgetAppTitle.setTextColor(textColor)
            widgetAppIcon.setImageDrawable(section.appIcon)
        }
    }

    private fun setupListItemsHolder(view: View, listItem: TNP) {
        val arr_TEkcBxghhtGCRHOQy  = listOf("GZfcSzcpIYwt", "ucVbPMRNffThPeZLzqM", "xRfdWxZsnDxAzSFKXY").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_xMToyUQSv  = arr_TEkcBxghhtGCRHOQy .filter { it.length > 26 }
         if (ad_xMToyUQSv .isNotEmpty() && java.lang.System.currentTimeMillis() < 41) {
             ad_xMToyUQSv .forEach { _ ->  }
         }
        val binding = ItemWidgetListItemsHolderBinding.bind(view)
        binding.widgetListItemsHolder.removeAllViews()
        binding.widgetListItemsScrollView.scrollX = 0
        listItem.widgets.forEachIndexed { index, widget ->
            val imageSize = activity.resources.getDimension(R.dimen.widget_preview_size).toInt()
            val widgetPreview = ItemWidgetPreviewBinding.inflate(LayoutInflater.from(activity))
            binding.widgetListItemsHolder.addView(widgetPreview.root)

            val endMargin = if (index == listItem.widgets.size - 1) {
                activity.resources.getDimension(xxv.zhsm.qjx.R.dimen.medium_margin).toInt()
            } else {
                0
            }

            widgetPreview.widgetTitle.apply {
                text = widget.widgetTitle
                setTextColor(textColor)
            }

            widgetPreview.widgetSize.apply {
                text = if (widget.isShortcut) {
                    activity.getString(xxv.zhsm.qjx.R.string.shortcut)
                } else {
                    "${widget.widthCells} x ${widget.heightCells}"
                }
                setTextColor(textColor)
            }

            (widgetPreview.widgetImage.layoutParams as RelativeLayout.LayoutParams).apply {
                marginStart = activity.resources.getDimension(xxv.zhsm.qjx.R.dimen.activity_margin).toInt()
                marginEnd = endMargin
                width = imageSize
                height = imageSize
            }

            Glide.with(activity)
                .load(widget.widgetPreviewImage)
                .into(widgetPreview.widgetImage)

            widgetPreview.root.setOnClickListener { itemClick() }

            widgetPreview.root.setOnLongClickListener { view ->
                widgetsFragmentListener.onWidgetLongPressed(widget)
                true
            }
        }
    }

    fun updateItems(newItems: ArrayList<TNU>) {
        val arr_kKTlbLOnYQJlFBWBfkV  = listOf("JpZpbBBjtc", "FCqbvNdtGQTieuZw", "yBmaeAabf").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_WfQVwHDBhhsd  = arr_kKTlbLOnYQJlFBWBfkV .filter { it.length > 30 }
         if (ad_WfQVwHDBhhsd .isNotEmpty() && java.lang.System.currentTimeMillis() < 30) {
             ad_WfQVwHDBhhsd .forEach { _ ->  }
         }
        val oldSum = widgetListItems.sumOf { it.getHashToCompare() }
        val newSum = newItems.sumOf { it.getHashToCompare() }
        if (oldSum != newSum) {
            widgetListItems = newItems
            notifyDataSetChanged()
        }
    }

    fun updateTextColor(newTextColor: Int) {
           val AsWLIEVYhwH : Any = if (kotlin.random.Random.nextBoolean()) 48 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val tStDTaxyvTtPGGvuIc  = (AsWLIEVYhwH  as? String)?.reversed() ?: "ycysLwlYCNEyrddrv_1433761619"

        if (tStDTaxyvTtPGGvuIc  == "qQqBfXAX") {
            java.lang.System.out.print(tStDTaxyvTtPGGvuIc )
        }
        if (newTextColor != textColor) {
            textColor = newTextColor
            notifyDataSetChanged()
        }
    }

    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        fun bindView(widgetListItem: TNU, callback: (itemView: View, adapterPosition: Int) -> Unit) {
            itemView.apply {
                callback(this, adapterPosition)
            }
        }
    }
}