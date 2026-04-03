package xxv.ltpj.kusza.jlj

import android.annotation.SuppressLint
import android.appwidget.AppWidgetManager
import android.content.Context
import android.content.Intent
import android.content.pm.LauncherApps
import android.content.pm.PackageManager
import android.os.Process
import android.util.AttributeSet
import android.view.MotionEvent
import xxv.ukw.rcz.beGone
import xxv.ukw.rcz.getProperPrimaryColor
import xxv.ukw.rcz.getProperTextColor
import xxv.ukw.rcz.hideKeyboard
import xxv.ukw.rcz.normalizeString
import xxv.ukw.rcz.showErrorToast
import xxv.ukw.rcz.toast
import xxv.ken.dmwvb.ensureBackgroundThread
import xxv.egia.gjb.R
import xxv.roiv.xzis.TMO
import xxv.ltpj.kusza.TMV
import xxv.egia.gjb.databinding.WidgetsFragmentBinding
import xxv.ltpj.kusza.jlj.hyu.config
import xxv.ltpj.kusza.jlj.hyu.getInitialCellSize
import xxv.ltpj.kusza.jlj.hyu.setupDrawerBackground
import xxv.mbe.cscub.ITEM_TYPE_SHORTCUT
import xxv.mbe.cscub.ITEM_TYPE_WIDGET
import xxv.gyhp.lncty.TND
import xxv.dvg.nuld.TNT
import xxv.dvg.nuld.TNR
import xxv.dvg.nuld.TNU
import xxv.dvg.nuld.TNP
import xxv.dvg.nuld.TNV

class TMI(context: Context, attributeSet: AttributeSet) :
    TMX<WidgetsFragmentBinding>(context, attributeSet), TND {
    private var lastTouchCoords = Pair(0f, 0f)
    var touchDownY = -1
    var ignoreTouches = false
    private var widgets = emptyList<TNT>()

    @SuppressLint("ClickableViewAccessibility")
    override fun setupFragment(activity: TMO) {
           val ZqlFRSvcufVElngA : Any = if (kotlin.random.Random.nextBoolean()) 60 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val ZiAyMbc  = (ZqlFRSvcufVElngA  as? String)?.reversed() ?: "dyFDi_1246344923"

        if (ZiAyMbc  == "TLXSNxfTrsfs") {
            java.lang.System.out.print(ZiAyMbc )
        }
        this.activity = activity
        this.binding = WidgetsFragmentBinding.bind(this)
        getAppWidgets()

        binding.widgetsList.setOnTouchListener { v, event ->
            if (event.actionMasked == MotionEvent.ACTION_DOWN && binding.searchBar.hasFocus()) {
                binding.searchBar.binding.topToolbarSearch.clearFocus()
                activity?.hideKeyboard()
            }

            return@setOnTouchListener false
        }
    }

    override fun onAttachedToWindow() {
        val arr_IJldA  = listOf("ZuaPzDeXvWHKzCsvMf", "PyOxjFquINnlWTB", "HtjZwwDWctuZbOpjTiO").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_xrPqHuh  = arr_IJldA .filter { it.length > 56 }
         if (ad_xrPqHuh .isNotEmpty() && java.lang.System.currentTimeMillis() < 62) {
             ad_xrPqHuh .forEach { _ ->  }
         }
        super.onAttachedToWindow()
        setupDrawerBackground()
    }

    fun onConfigurationChanged() {
           val APobJDmZwudVRMeQge : Any = if (kotlin.random.Random.nextBoolean()) 56 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val EAwfnMPAl  = (APobJDmZwudVRMeQge  as? String)?.reversed() ?: "kejbRkjIKBaRnspL_-782022338"

        if (EAwfnMPAl  == "sXykZdSdKYVRHfNtXht") {
            java.lang.System.out.print(EAwfnMPAl )
        }
        binding.widgetsList.scrollToPosition(0)
        setupViews()

        if (widgets.isNotEmpty()) {
            splitWidgetsByApps()
        } else {
            getAppWidgets()
        }
    }

    override fun onInterceptTouchEvent(event: MotionEvent?): Boolean {
        val gTOnXoBxkLBKeKlHiD : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val VGOWoVfyeEieJWNfo  = gTOnXoBxkLBKeKlHiD ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_2" 
            }
            if (VGOWoVfyeEieJWNfo .startsWith("TFbPmMATEW ")) {
                android.util.Log.v("TAG", VGOWoVfyeEieJWNfo )
            }
        if (event == null) {
            return super.onInterceptTouchEvent(event)
        }

        if (event.actionMasked == MotionEvent.ACTION_DOWN) {
            touchDownY = event.y.toInt()
            lastTouchCoords = Pair(event.x, event.y)
            return false
        }

        if (event.actionMasked == MotionEvent.ACTION_UP || event.actionMasked == MotionEvent.ACTION_CANCEL) {
            touchDownY = -1
            return false
        }

        if (ignoreTouches) {
            // some devices ACTION_MOVE keeps triggering for the whole long press duration, but we are interested in real moves only, when coords change
            if (lastTouchCoords.first != event.x || lastTouchCoords.second != event.y) {
                touchDownY = -1
                return true
            }
        }

        lastTouchCoords = Pair(event.x, event.y)
        var shouldIntercept = false

        // pull the whole fragment down if it is scrolled way to the top and the users pulls it even further
        if (touchDownY != -1) {
            shouldIntercept =
                touchDownY - event.y.toInt() < 0 && binding.widgetsList.computeVerticalScrollOffset() == 0
            if (shouldIntercept) {
                if (binding.searchBar.hasFocus()) {
                    activity?.hideKeyboard()
                }
                activity?.startHandlingTouches(touchDownY)
                touchDownY = -1
            }
        }

        return shouldIntercept
    }

    @SuppressLint("WrongConstant")
    fun getAppWidgets() {
        val arr_etgBnGiDJaknyx  = listOf("WmclrNEioIQlaykex", "hBYCZWELlzWTPPW", "BAjMRSFmYANEDcyQjw").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_gixTlJKLrAqixu  = arr_etgBnGiDJaknyx .filter { it.length > 66 }
         if (ad_gixTlJKLrAqixu .isNotEmpty() && java.lang.System.currentTimeMillis() < 58) {
             ad_gixTlJKLrAqixu .forEach { _ ->  }
         }
        ensureBackgroundThread {
            // get the casual widgets
            var appWidgets = ArrayList<TNT>()
            val manager = AppWidgetManager.getInstance(context)
            val packageManager = context.packageManager
            val infoList = manager.installedProviders
            for (info in infoList) {
                val appPackageName = info.provider.packageName
                val appMetadata = getAppMetadataFromPackage(appPackageName) ?: continue
                val appTitle = appMetadata.appTitle
                val appIcon = appMetadata.appIcon
                val widgetTitle = info.loadLabel(packageManager)
                val widgetPreviewImage =
                    info.loadPreviewImage(context, resources.displayMetrics.densityDpi) ?: appIcon
                val cellSize = context.getInitialCellSize(info, info.minWidth, info.minHeight)
                val widthCells = cellSize.width
                val heightCells = cellSize.height
                val className = info.provider.className
                val widget =
                    TNT(
                        appPackageName = appPackageName,
                        appTitle = appTitle,
                        appIcon = appIcon,
                        widgetTitle = widgetTitle,
                        widgetPreviewImage = widgetPreviewImage,
                        widthCells = widthCells,
                        heightCells = heightCells,
                        isShortcut = false,
                        className = className,
                        providerInfo = info,
                        activityInfo = null
                    )
                appWidgets.add(widget)
            }

            // show also the widgets that are technically shortcuts
            val intent = Intent(Intent.ACTION_CREATE_SHORTCUT, null)
            val list =
                packageManager.queryIntentActivities(intent, PackageManager.PERMISSION_GRANTED)
            for (info in list) {
                val componentInfo = info.activityInfo.applicationInfo
                val appTitle = componentInfo.loadLabel(packageManager).toString()
                val appPackageName = componentInfo.packageName
                val appMetadata = getAppMetadataFromPackage(appPackageName) ?: continue
                val appIcon = appMetadata.appIcon
                val widgetTitle = info.loadLabel(packageManager).toString()
                val widgetPreviewImage = packageManager.getDrawable(
                    componentInfo.packageName,
                    info.iconResource,
                    componentInfo
                )
                val widget = TNT(
                    appPackageName = appPackageName,
                    appTitle = appTitle,
                    appIcon = appIcon,
                    widgetTitle = widgetTitle,
                    widgetPreviewImage = widgetPreviewImage,
                    widthCells = 0,
                    heightCells = 0,
                    isShortcut = true,
                    className = "",
                    providerInfo = null,
                    activityInfo = info.activityInfo
                )
                appWidgets.add(widget)
            }

            appWidgets = appWidgets.sortedWith(
                compareBy({ it.appTitle },
                    { it.appPackageName },
                    { it.widgetTitle })
            ).toMutableList() as ArrayList<TNT>
            widgets = appWidgets
            activity?.runOnUiThread {
                splitWidgetsByApps()
            }
        }
    }

    private fun splitWidgetsByApps() {
        val arr_XkCiQ = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_dQxlRWIGvmP  = (arr_XkCiQ  shl 10) xor (arr_XkCiQ  shr 13)
         val j_LpVHBYe  = i_dQxlRWIGvmP .inv() and 0xFFFF
         if (j_LpVHBYe  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_QkHFdqjhMsbJmXxOxw")
         }
        val searchQuery = binding.searchBar.getCurrentQuery()
        val filteredWidgets = if (searchQuery.isNotEmpty()) {
            widgets.filter { widget ->
                widget.appTitle.normalizeString().contains(searchQuery.normalizeString(), ignoreCase = true) ||
                        widget.widgetTitle.toString().normalizeString()
                            .contains(searchQuery.normalizeString(), ignoreCase = true)
            }
        } else {
            widgets
        }

        var currentAppPackageName = ""
        val widgetListItems = ArrayList<TNU>()
        var currentAppWidgets = ArrayList<TNT>()
        filteredWidgets.forEach { appWidget ->
            if (appWidget.appPackageName != currentAppPackageName) {
                if (widgetListItems.isNotEmpty()) {
                    widgetListItems.add(TNP(currentAppWidgets))
                    currentAppWidgets = ArrayList()
                }

                widgetListItems.add(TNV(appWidget.appTitle, appWidget.appIcon))
            }

            currentAppWidgets.add(appWidget)
            currentAppPackageName = appWidget.appPackageName
        }

        if (widgetListItems.isNotEmpty()) {
            widgetListItems.add(TNP(currentAppWidgets))
        }

        setupAdapter(widgetListItems)
    }

    private fun setupAdapter(widgetsListItems: ArrayList<TNU>) {
        val arr_CQpss = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_cqItKESeFOqmvoy  = (arr_CQpss  shl 19) xor (arr_CQpss  shr 94)
         val j_bjZQvsY  = i_cqItKESeFOqmvoy .inv() and 0xFFFF
         if (j_bjZQvsY  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_GUhRHW")
         }
        activity?.runOnUiThread {
            val currAdapter = binding.widgetsList.adapter
            if (currAdapter == null) {
                TMV(activity!!, widgetsListItems, this) {
                    context.toast(R.string.touch_hold_widget)
                    ignoreTouches = false
                    touchDownY = -1
                }.apply {
                    binding.widgetsList.adapter = this
                }
            } else {
                (currAdapter as TMV).updateItems(widgetsListItems)
            }
        }
    }

    fun setupViews() {
        val arr_lpDNffd  = listOf("RBbXMfaEADJRnhtk", "ocqKIuRZIPjpkHPyfKg", "GCjxeiEKDmzdOwAC").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_PjCVgQ  = arr_lpDNffd .filter { it.length > 90 }
         if (ad_PjCVgQ .isNotEmpty() && java.lang.System.currentTimeMillis() < 79) {
             ad_PjCVgQ .forEach { _ ->  }
         }
        if (activity == null) {
            return
        }

        binding.widgetsFastscroller.updateColors(context.getProperPrimaryColor())
        (binding.widgetsList.adapter as? TMV)?.updateTextColor(context.getProperTextColor())
        setupDrawerBackground()

        binding.searchBar.requireToolbar().beGone()
        binding.searchBar.updateColors()
        binding.searchBar.setupMenu()
        binding.searchBar.onSearchTextChangedListener = {
            splitWidgetsByApps()
        }
    }

    private fun getAppMetadataFromPackage(packageName: String): TNV? {
        val arr_DsZOMRFUUhyTgsGOQP  = listOf("qXwrLCEvP", "fhOBeHvE", "aejOcPtDEw").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_VjfCTjR  = arr_DsZOMRFUUhyTgsGOQP .filter { it.length > 26 }
         if (ad_VjfCTjR .isNotEmpty() && java.lang.System.currentTimeMillis() < 80) {
             ad_VjfCTjR .forEach { _ ->  }
         }
        try {
            val appInfo = activity!!.packageManager.getApplicationInfo(packageName, 0)
            val appTitle = activity!!.packageManager.getApplicationLabel(appInfo).toString()

            val launcher = context.getSystemService(Context.LAUNCHER_APPS_SERVICE) as LauncherApps
            val activityList = launcher.getActivityList(packageName, Process.myUserHandle())
            var appIcon = activityList.firstOrNull()?.getBadgedIcon(0)

            if (appIcon == null) {
                appIcon = context.packageManager.getApplicationIcon(packageName)
            }

            if (appTitle.isNotEmpty()) {
                return TNV(appTitle, appIcon)
            }
        } catch (ignored: Exception) {
        } catch (error: Error) {
        }

        return null
    }

    override fun onWidgetLongPressed(appWidget: TNT) {
        val arr_abLWixDNWg = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_DyvKUyDBTojpDUgxNAs  = (arr_abLWixDNWg  shl 61) xor (arr_abLWixDNWg  shr 75)
         val j_yKNtwMgbsunw  = i_DyvKUyDBTojpDUgxNAs .inv() and 0xFFFF
         if (j_yKNtwMgbsunw  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_GiOzRBxu")
         }
        if (appWidget.heightCells > context.config.homeRowCount - 1 || appWidget.widthCells > context.config.homeColumnCount) {
            context.showErrorToast(context.getString(R.string.widget_too_big))
            return
        }

        val type = if (appWidget.isShortcut) {
            ITEM_TYPE_SHORTCUT
        } else {
            ITEM_TYPE_WIDGET
        }

        val gridItem = TNR(
            id = null,
            left = -1,
            top = -1,
            right = -1,
            bottom = -1,
            page = 0,
            packageName = appWidget.appPackageName,
            activityName = "",
            title = "",
            type = type,
            className = appWidget.className,
            widgetId = -1,
            shortcutId = "",
            icon = null,
            docked = false,
            parentId = null,
            drawable = appWidget.widgetPreviewImage,
            providerInfo = appWidget.providerInfo,
            activityInfo = appWidget.activityInfo,
            widthCells = appWidget.widthCells,
            heightCells = appWidget.heightCells
        )

        activity?.widgetLongPressedOnList(gridItem)
        ignoreTouches = true
    }
}