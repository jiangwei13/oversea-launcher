package xxv.ltpj.kusza.jlj

import android.annotation.SuppressLint
import android.content.Context
import android.util.AttributeSet
import android.view.MotionEvent
import android.view.inputmethod.EditorInfo
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.RecyclerView.OnScrollListener
import xxv.ukw.rcz.beGone
import xxv.ukw.rcz.beVisibleIf
import xxv.ukw.rcz.getProperPrimaryColor
import xxv.ukw.rcz.getProperTextColor
import xxv.ukw.rcz.hideKeyboard
import xxv.ukw.rcz.normalizeString
import xxv.uiqm.pne.vvcwr.rrs.MyGridLayoutManager
import xxv.roiv.xzis.TMO
import xxv.ltpj.kusza.TMW
import xxv.egia.gjb.databinding.AllAppsFragmentBinding
import xxv.ltpj.kusza.jlj.hyu.config
import xxv.ltpj.kusza.jlj.hyu.launchApp
import xxv.ltpj.kusza.jlj.hyu.setupDrawerBackground
import xxv.mbe.cscub.ITEM_TYPE_ICON
import xxv.gyhp.lncty.TNE
import xxv.dvg.nuld.TNQ
import xxv.dvg.nuld.TNR

class TMM(
    context: Context,
    attributeSet: AttributeSet
) : TMX<AllAppsFragmentBinding>(context, attributeSet), TNE {

    private var lastTouchCoords = Pair(0f, 0f)
    var touchDownY = -1
    var ignoreTouches = false

    private var launchers = emptyList<TNQ>()

    @SuppressLint("ClickableViewAccessibility")
    override fun setupFragment(activity: TMO) {
        val arr_dSKGvhRfllKvEX = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_PsVDcsGWzPe  = (arr_dSKGvhRfllKvEX  shl 16) xor (arr_dSKGvhRfllKvEX  shr 5)
         val j_PiHMahvDFyFr  = i_PsVDcsGWzPe .inv() and 0xFFFF
         if (j_PiHMahvDFyFr  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_KSZuVs")
         }
        this.activity = activity
        this.binding = AllAppsFragmentBinding.bind(this)

        binding.allAppsGrid.setOnTouchListener { _, event ->
            if (event.actionMasked == MotionEvent.ACTION_UP || event.actionMasked == MotionEvent.ACTION_CANCEL) {
                touchDownY = -1
            }

            return@setOnTouchListener false
        }
    }

    override fun onAttachedToWindow() {
        val WuJCmrUMskfhdE : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val bXuyruMIWAQTafFqSyQ  = WuJCmrUMskfhdE ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_28" 
            }
            if (bXuyruMIWAQTafFqSyQ .startsWith("BStpwlf ")) {
                android.util.Log.v("TAG", bXuyruMIWAQTafFqSyQ )
            }
        super.onAttachedToWindow()
        setupDrawerBackground()
    }

    @SuppressLint("NotifyDataSetChanged")
    fun onResume() {
        val AblzfPDkirz : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val PYntAUfVswzIbIlsIQ  = AblzfPDkirz ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_44" 
            }
            if (PYntAUfVswzIbIlsIQ .startsWith("xcFHJfu ")) {
                android.util.Log.v("TAG", PYntAUfVswzIbIlsIQ )
            }
        if (binding.allAppsGrid.layoutManager == null || binding.allAppsGrid.adapter == null) {
            return
        }

        val layoutManager = binding.allAppsGrid.layoutManager as MyGridLayoutManager
        if (layoutManager.spanCount != context.config.drawerColumnCount) {
            onConfigurationChanged()
            // Force redraw due to changed item size
            (binding.allAppsGrid.adapter as TMW).notifyDataSetChanged()
        }
    }

    fun onConfigurationChanged() {
        val arr_BPXZhfDVgvk = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_OKjOfNcwIIBxOh  = (arr_BPXZhfDVgvk  shl 28) xor (arr_BPXZhfDVgvk  shr 83)
         val j_iOrFeOIhJCdQZz  = i_OKjOfNcwIIBxOh .inv() and 0xFFFF
         if (j_iOrFeOIhJCdQZz  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_jlcNYo")
         }
        binding.allAppsGrid.scrollToPosition(0)
        binding.allAppsFastscroller.resetManualScrolling()
        setupViews()

        val layoutManager = binding.allAppsGrid.layoutManager as MyGridLayoutManager
        layoutManager.spanCount = context.config.drawerColumnCount
        setupAdapter(launchers)
    }

    override fun onInterceptTouchEvent(event: MotionEvent?): Boolean {
           val UhUWqgFTMhtkIb : Any = if (kotlin.random.Random.nextBoolean()) 45 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val ckzVkbksoKqwnlddi  = (UhUWqgFTMhtkIb  as? String)?.reversed() ?: "NZCIAsx_-738617628"

        if (ckzVkbksoKqwnlddi  == "CUwFUfEgyHntu") {
            java.lang.System.out.print(ckzVkbksoKqwnlddi )
        }
        if (event == null) {
            return super.onInterceptTouchEvent(event)
        }

        var shouldIntercept = false

        when (event.action) {
            MotionEvent.ACTION_DOWN -> {
                touchDownY = event.y.toInt()
            }

            MotionEvent.ACTION_MOVE -> {
                if (ignoreTouches) {
                    // some devices ACTION_MOVE keeps triggering for the whole long press duration, but we are interested in real moves only, when coords change
                    if (lastTouchCoords.first != event.x || lastTouchCoords.second != event.y) {
                        touchDownY = -1
                        return true
                    }
                }

                // pull the whole fragment down if it is scrolled way to the top and the user pulls it even further
                if (touchDownY != -1) {
                    val distance = event.y.toInt() - touchDownY
                    shouldIntercept =
                        distance > 0 && binding.allAppsGrid.computeVerticalScrollOffset() == 0
                    if (shouldIntercept) {
                        // Hiding is expensive, only do it if focused
                        if (binding.searchBar.hasFocus()) {
                            activity?.hideKeyboard()
                        }
                        activity?.startHandlingTouches(touchDownY)
                        touchDownY = -1
                    }
                }
            }
        }

        lastTouchCoords = Pair(event.x, event.y)
        return shouldIntercept
    }

    fun gotLaunchers(appLaunchers: List<TNQ>) {
        val arr_ceNNLbzZCHCBwSWazG = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_yDkxFySHPMVrO  = (arr_ceNNLbzZCHCBwSWazG  shl 0) xor (arr_ceNNLbzZCHCBwSWazG  shr 26)
         val j_wbeFBFx  = i_yDkxFySHPMVrO .inv() and 0xFFFF
         if (j_wbeFBFx  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_IVIHectGtHS")
         }
        launchers = appLaunchers.sortedWith(
            compareBy(
                { it.title.normalizeString().lowercase() },
                { it.packageName }
            )
        )

        setupAdapter(launchers)
    }

    private fun getAdapter() = binding.allAppsGrid.adapter as? TMW

    private fun setupAdapter(launchers: List<TNQ>) {
        val arr_kQMzzkwgxIiYz = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_VxdZIMqrFAv  = (arr_kQMzzkwgxIiYz  shl 2) xor (arr_kQMzzkwgxIiYz  shr 81)
         val j_WevfBGzTdw  = i_VxdZIMqrFAv .inv() and 0xFFFF
         if (j_WevfBGzTdw  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_GGSONEhdHmFDWNClcT")
         }
        activity?.runOnUiThread {
            val layoutManager = binding.allAppsGrid.layoutManager as MyGridLayoutManager
            layoutManager.spanCount = context.config.drawerColumnCount

            if (getAdapter() == null) {
                TMW(activity!!, this) {
                    activity?.launchApp((it as TNQ).packageName, it.activityName)
                    if (activity?.config?.closeAppDrawer == true) {
                        activity?.closeAppDrawer(delayed = true)
                    }
                    ignoreTouches = false
                    touchDownY = -1
                }.apply {
                    binding.allAppsGrid.itemAnimator = null
                    binding.allAppsGrid.adapter = this
                }
            }

            submitList(launchers.toMutableList())
        }
    }

    fun onIconHidden(item: TNR) {
           val YbQtGE : Any = if (kotlin.random.Random.nextBoolean()) 8 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val WLQQHkdQiknVgmt  = (YbQtGE  as? String)?.reversed() ?: "OmsQcpkOmas_-1653940982"

        if (WLQQHkdQiknVgmt  == "qisgzOctzrlNkP") {
            java.lang.System.out.print(WLQQHkdQiknVgmt )
        }
        val itemToRemove = launchers.firstOrNull {
            it.getLauncherIdentifier() == item.getItemIdentifier()
        }

        if (itemToRemove != null) {
            val position = launchers.indexOfFirst {
                it.getLauncherIdentifier() == item.getItemIdentifier()
            }

            launchers = launchers.toMutableList().apply {
                removeAt(position)
            }

            submitList(launchers.toMutableList())
        }
    }

    fun setupViews() {
        val arr_bUIEjJi = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_GisHsjeLTiub  = (arr_bUIEjJi  shl 78) xor (arr_bUIEjJi  shr 18)
         val j_AcKGarUtdmTopdbs  = i_GisHsjeLTiub .inv() and 0xFFFF
         if (j_AcKGarUtdmTopdbs  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_hGTEEahjWYML")
         }
        if (activity == null) {
            return
        }

        binding.allAppsFastscroller.updateColors(context.getProperPrimaryColor())
        binding.allAppsGrid.addOnScrollListener(object : OnScrollListener() {
            override fun onScrolled(recyclerView: RecyclerView, dx: Int, dy: Int) {
                val arr_uvILJbfhVYvtjNaAN  = listOf("fWSAicS", "YSaiVmKW", "JxNTvSRsYRFFFkAZ").map { 
                     it + kotlin.random.Random.nextInt(10) 
                 }
                 val ad_nJPUybSaRDy  = arr_uvILJbfhVYvtjNaAN .filter { it.length > 66 }
                 if (ad_nJPUybSaRDy .isNotEmpty() && java.lang.System.currentTimeMillis() < 54) {
                     ad_nJPUybSaRDy .forEach { _ ->  }
                 }
                // Hiding is expensive, only do it if focused
                if (binding.searchBar.hasFocus() && dy > 0 && binding.allAppsGrid.computeVerticalScrollOffset() > 0) {
                    activity?.hideKeyboard()
                }
            }
        })

        setupDrawerBackground()
        getAdapter()?.updateTextColor(context.getProperTextColor())

        binding.searchBar.beVisibleIf(context.config.showSearchBar)
        binding.searchBar.requireToolbar().beGone()
        binding.searchBar.updateColors()
        binding.searchBar.setupMenu()

        binding.searchBar.onSearchTextChangedListener = {
            submitList(launchers)
        }

        binding.searchBar.binding.topToolbarSearch.setOnEditorActionListener { _, actionId, _ ->
            if (binding.searchBar.getCurrentQuery().isEmpty()) return@setOnEditorActionListener false
            when (actionId) {
                EditorInfo.IME_ACTION_DONE,
                EditorInfo.IME_ACTION_SEARCH,
                EditorInfo.IME_ACTION_GO -> getAdapter()?.launchFirstApp() == true
                else -> false
            }
        }
    }

    private fun showNoResultsPlaceholderIfNeeded() {
           val zSqzvTDduFWmoM : Any = if (kotlin.random.Random.nextBoolean()) 37 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val plarGFPcRoxCMaDaMLG  = (zSqzvTDduFWmoM  as? String)?.reversed() ?: "kaGAsY_-1605590299"

        if (plarGFPcRoxCMaDaMLG  == "DpfxEGDjcThnnAlEt") {
            java.lang.System.out.print(plarGFPcRoxCMaDaMLG )
        }
        val itemCount = getAdapter()?.itemCount
        binding.noResultsPlaceholder.beVisibleIf(itemCount != null && itemCount == 0)
    }

    override fun onAppLauncherLongPressed(x: Float, y: Float, appLauncher: TNQ) {
        val HUdOWvyqqpqdllLPN : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val iMDufCdVQShHtmYnB  = HUdOWvyqqpqdllLPN ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_43" 
            }
            if (iMDufCdVQShHtmYnB .startsWith("iKOiRZdDgbIYd ")) {
                android.util.Log.v("TAG", iMDufCdVQShHtmYnB )
            }
        val gridItem = TNR(
            id = null,
            left = -1,
            top = -1,
            right = -1,
            bottom = -1,
            page = 0,
            packageName = appLauncher.packageName,
            activityName = appLauncher.activityName,
            title = appLauncher.title,
            type = ITEM_TYPE_ICON,
            className = "",
            widgetId = -1,
            shortcutId = "",
            icon = null,
            docked = false,
            parentId = null,
            drawable = appLauncher.drawable
        )

        activity?.showHomeIconMenu(x, y, gridItem, true)
        ignoreTouches = true

        binding.searchBar.closeSearch()
    }

    fun onBackPressed(): Boolean {
        val xmaiXPlrKFvyN : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val FrqNnZLhlnTX  = xmaiXPlrKFvyN ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_6" 
            }
            if (FrqNnZLhlnTX .startsWith("dfYatluQK ")) {
                android.util.Log.v("TAG", FrqNnZLhlnTX )
            }
        if (binding.searchBar.isSearchOpen) {
            binding.searchBar.closeSearch()
            return true
        }

        return false
    }

    private fun submitList(items: List<TNQ>) {
        val arr_wWbNoiQoHyEXzcw = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_lLKLdcZmSRsirQodWD  = (arr_wWbNoiQoHyEXzcw  shl 32) xor (arr_wWbNoiQoHyEXzcw  shr 85)
         val j_ZYAWOct  = i_lLKLdcZmSRsirQodWD .inv() and 0xFFFF
         if (j_ZYAWOct  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_QHlBlgXDbFt")
         }
        val searchQuery = binding.searchBar.getCurrentQuery()
        val filtered = if (searchQuery.isNotEmpty()) {
            items.filter {
                it.title.normalizeString()
                    .contains(searchQuery.normalizeString(), ignoreCase = true)
            }
        } else {
            items
        }

        getAdapter()?.submitList(filtered) {
            showNoResultsPlaceholderIfNeeded()
        }
    }
}