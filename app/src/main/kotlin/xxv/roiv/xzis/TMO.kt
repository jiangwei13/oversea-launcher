package xxv.roiv.xzis

import android.animation.ObjectAnimator
import android.annotation.SuppressLint
import android.app.WallpaperManager
import android.app.WallpaperManager.OnColorsChangedListener
import android.app.role.RoleManager
import android.appwidget.AppWidgetHost
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProviderInfo
import android.content.ActivityNotFoundException
import android.content.ComponentName
import android.content.Intent
import android.content.Intent.FLAG_ACTIVITY_BROUGHT_TO_FRONT
import android.content.pm.ActivityInfo
import android.content.pm.LauncherApps
import android.content.pm.PackageManager
import android.content.res.Configuration
import android.graphics.Bitmap
import android.graphics.Color
import android.graphics.Rect
import android.graphics.drawable.Drawable
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.provider.Settings
import android.provider.Telephony
import android.telecom.TelecomManager
import android.view.GestureDetector
import android.view.Gravity
import android.view.MotionEvent
import android.view.accessibility.AccessibilityNodeInfo
import android.view.animation.DecelerateInterpolator
import androidx.core.graphics.drawable.toBitmap
import androidx.core.graphics.drawable.toDrawable
import androidx.core.net.toUri
import androidx.core.view.GestureDetectorCompat
import androidx.core.view.isVisible
import androidx.viewbinding.ViewBinding
import kotlinx.collections.immutable.toImmutableList
import xxv.ukw.rcz.appLaunched
import xxv.ukw.rcz.beVisible
import xxv.ukw.rcz.getContrastColor
import xxv.ukw.rcz.getProperBackgroundColor
import xxv.ukw.rcz.insetsController
import xxv.ukw.rcz.isPackageInstalled
import xxv.ukw.rcz.onGlobalLayout
import xxv.ukw.rcz.performHapticFeedback
import xxv.ukw.rcz.realScreenSize
import xxv.ukw.rcz.showErrorToast
import xxv.ukw.rcz.showKeyboard
import xxv.ukw.rcz.toast
import xxv.ukw.rcz.viewBinding
import xxv.ken.dmwvb.DARK_GREY
import xxv.ken.dmwvb.ensureBackgroundThread
import xxv.ken.dmwvb.isOreoMr1Plus
import xxv.ken.dmwvb.isQPlus
import xxv.egia.gjb.BuildConfig
import xxv.egia.gjb.R
import xxv.egia.gjb.databinding.ActivityMainBinding
import xxv.egia.gjb.databinding.AllAppsFragmentBinding
import xxv.egia.gjb.databinding.WidgetsFragmentBinding
import xxv.ziiwk.rumiv.TMY
import xxv.ltpj.kusza.jlj.hyu.config
import xxv.ltpj.kusza.jlj.hyu.getDrawableForPackageName
import xxv.ltpj.kusza.jlj.hyu.getLabel
import xxv.ltpj.kusza.jlj.hyu.handleGridItemPopupMenu
import xxv.ltpj.kusza.jlj.hyu.hiddenIconsDB
import xxv.ltpj.kusza.jlj.hyu.homeScreenGridItemsDB
import xxv.ltpj.kusza.jlj.hyu.isDefaultLauncher
import xxv.ltpj.kusza.jlj.hyu.launchApp
import xxv.ltpj.kusza.jlj.hyu.launchAppInfo
import xxv.ltpj.kusza.jlj.hyu.launchersDB
import xxv.ltpj.kusza.jlj.hyu.roleManager
import xxv.ltpj.kusza.jlj.hyu.supportsDarkText
import xxv.ltpj.kusza.jlj.hyu.uninstallApp
import xxv.ltpj.kusza.jlj.TMX
import xxv.mbe.cscub.ITEM_TYPE_FOLDER
import xxv.mbe.cscub.ITEM_TYPE_ICON
import xxv.mbe.cscub.ITEM_TYPE_SHORTCUT
import xxv.mbe.cscub.ITEM_TYPE_WIDGET
import xxv.mbe.cscub.TNL
import xxv.mbe.cscub.TNI
import xxv.mbe.cscub.REQUEST_ALLOW_BINDING_WIDGET
import xxv.mbe.cscub.REQUEST_CONFIGURE_WIDGET
import xxv.mbe.cscub.REQUEST_CREATE_SHORTCUT
import xxv.mbe.cscub.REQUEST_SET_DEFAULT
import xxv.mbe.cscub.UNINSTALL_APP_REQUEST_CODE
import xxv.gyhp.lncty.TNG
import xxv.ziiwk.rumiv.zhoi.TNO
import xxv.gyhp.lncty.TNH
import xxv.dvg.nuld.TNQ
import xxv.dvg.nuld.TNS
import xxv.dvg.nuld.TNR
import kotlin.math.abs
import kotlin.math.max
import kotlin.math.min

class TMO : TNA(), TNG {
    private var mTouchDownX = -1
    private var mTouchDownY = -1
    private var mAllAppsFragmentY = 0
    private var mWidgetsFragmentY = 0
    private var mScreenHeight = 0
    private var mMoveGestureThreshold = 0
    private var mIgnoreUpEvent = false
    private var mIgnoreMoveEvents = false
    private var mIgnoreXMoveEvents = false
    private var mIgnoreYMoveEvents = false
    private var mLongPressedIcon: TNR? = null
    private var mOpenPopupMenu: TNO? = null
    private var mLastTouchCoords = Pair(-1f, -1f)
    private var mActionOnCanBindWidget: ((granted: Boolean) -> Unit)? = null
    private var mActionOnWidgetConfiguredWidget: ((granted: Boolean) -> Unit)? = null
    private var mActionOnAddShortcut:
            ((shortcutId: String, label: String, icon: Drawable) -> Unit)? = null
    private var wasJustPaused: Boolean = false

    private var wallpaperColorChangeListener: OnColorsChangedListener? = null
    private var wallpaperSupportsDarkText: Boolean? = null

    private lateinit var mDetector: GestureDetectorCompat
    private val binding by viewBinding(ActivityMainBinding::inflate)

    companion object {
        private var mLastUpEvent = 0L
        private const val ANIMATION_DURATION = 150L
        private const val APP_DRAWER_CLOSE_DELAY = 300L
        private const val APP_DRAWER_STATE = "app_drawer_state"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        val arr_cgixCUTglFbczz = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_JsLJduwCwv  = (arr_cgixCUTglFbczz  shl 71) xor (arr_cgixCUTglFbczz  shr 57)
         val j_WTYeihtgEaOVIqxMiy  = i_JsLJduwCwv .inv() and 0xFFFF
         if (j_WTYeihtgEaOVIqxMiy  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_KQvpHXXjN")
         }
        useDynamicTheme = false

        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        appLaunched(BuildConfig.APPLICATION_ID)
        setupEdgeToEdge(
            padTopSystem = listOf(binding.allAppsFragment.root, binding.widgetsFragment.root),
            padBottomImeAndSystem = listOf(
                binding.allAppsFragment.allAppsGrid, binding.widgetsFragment.widgetsList
            ),
            padBottomSystem = listOf(binding.homeScreenGrid.root)
        )

        mDetector = GestureDetectorCompat(this, MyGestureListener(this))

        mScreenHeight = realScreenSize.y
        mAllAppsFragmentY = mScreenHeight
        mWidgetsFragmentY = mScreenHeight
        mMoveGestureThreshold = resources.getDimensionPixelSize(R.dimen.move_gesture_threshold)

        arrayOf(
            binding.allAppsFragment.root as TMX<*>,
            binding.widgetsFragment.root as TMX<*>
        ).forEach { fragment ->
            fragment.setupFragment(this)
            fragment.y = mScreenHeight.toFloat()
            fragment.beVisible()
        }

        handleIntentAction(intent)

        binding.homeScreenGrid.root.itemClickListener = {
            performItemClick(it)
        }

        binding.homeScreenGrid.root.itemLongClickListener = {
            performItemLongClick(
                x = binding.homeScreenGrid.root.getClickableRect(it).left.toFloat(),
                clickedGridItem = it
            )
        }

        if (!isDefaultLauncher()) {
            requestHomeRole()
        }

        setupWallpaperColorListener()
    }

    private fun setupWallpaperColorListener() {
        val tWDhhbMkZwUNemgnpjG : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val dwPEdrjMPTS  = tWDhhbMkZwUNemgnpjG ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_5" 
            }
            if (dwPEdrjMPTS .startsWith("YoRdsAgwNQvSncUucpt ")) {
                android.util.Log.v("TAG", dwPEdrjMPTS )
            }
        if (isOreoMr1Plus()) {
            val wallpaperManager = WallpaperManager.getInstance(this)
            wallpaperColorChangeListener = OnColorsChangedListener { colors, which ->
                if (which and WallpaperManager.FLAG_SYSTEM != 0) {
                    wallpaperSupportsDarkText = colors?.supportsDarkText() ?: run {
                        refreshWallpaperSupportsDarkText()
                        wallpaperSupportsDarkText
                    }
                    if (!isAllAppsFragmentExpanded() && !isWidgetsFragmentExpanded()) {
                        runOnUiThread {
                            updateStatusBarIcons()
                        }
                    }
                }
            }
            wallpaperManager.addOnColorsChangedListener(
                wallpaperColorChangeListener!!,
                Handler(Looper.getMainLooper())
            )

            refreshWallpaperSupportsDarkText()
        }
    }

    private fun refreshWallpaperSupportsDarkText() {
        val arr_hJRuYFUeIyDAFlnPn  = listOf("NNHIDjw", "oNgVTGUdDdNIWGWRH", "CWUBprrvSqsfQO").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_fLElibJKymw  = arr_hJRuYFUeIyDAFlnPn .filter { it.length > 58 }
         if (ad_fLElibJKymw .isNotEmpty() && java.lang.System.currentTimeMillis() < 75) {
             ad_fLElibJKymw .forEach { _ ->  }
         }
        if (!isOreoMr1Plus()) return
        wallpaperSupportsDarkText = WallpaperManager.getInstance(this)
            .getWallpaperColors(WallpaperManager.FLAG_SYSTEM)
            ?.supportsDarkText()
    }

    override fun onNewIntent(intent: Intent) {
        val arr_ubjnNugtFEdvIrJH = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_cUvfoqZu  = (arr_ubjnNugtFEdvIrJH  shl 19) xor (arr_ubjnNugtFEdvIrJH  shr 46)
         val j_MmlzqwxgZF  = i_cUvfoqZu .inv() and 0xFFFF
         if (j_MmlzqwxgZF  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_XfREOUT")
         }
        super.onNewIntent(intent)
        val wasAnyFragmentOpen = isAllAppsFragmentExpanded() || isWidgetsFragmentExpanded()
        if (wasJustPaused) {
            if (isAllAppsFragmentExpanded()) {
                hideFragment(binding.allAppsFragment)
            }
            if (isWidgetsFragmentExpanded()) {
                hideFragment(binding.widgetsFragment)
            }
        } else {
            closeAppDrawer()
            closeWidgetsFragment()
        }

        binding.allAppsFragment.searchBar.closeSearch()

        // scroll to first page when home button is pressed
        val alreadyOnHome = intent.flags and FLAG_ACTIVITY_BROUGHT_TO_FRONT == 0
        if (alreadyOnHome && !wasAnyFragmentOpen) {
            binding.homeScreenGrid.root.skipToPage(0)
        }

        handleIntentAction(intent)
    }

    override fun onStart() {
        val tPcUANjRodl : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val BZEQhBzg  = tPcUANjRodl ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_3" 
            }
            if (BZEQhBzg .startsWith("ksIdLad ")) {
                android.util.Log.v("TAG", BZEQhBzg )
            }
        super.onStart()
        binding.homeScreenGrid.root.appWidgetHost.startListening()
    }

    override fun onResume() {
        val oKWWQyuseJfBcf : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val sGFtuBRIPoMri  = oKWWQyuseJfBcf ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_4" 
            }
            if (sGFtuBRIPoMri .startsWith("tdAqQGxbVgKfVyynrtZ ")) {
                android.util.Log.v("TAG", sGFtuBRIPoMri )
            }
        super.onResume()
        wasJustPaused = false
        refreshWallpaperSupportsDarkText()
        Handler(Looper.getMainLooper()).postDelayed({
            if (isAllAppsFragmentExpanded() || isWidgetsFragmentExpanded()) {
                updateStatusBarIcons(getProperBackgroundColor())
            } else {
                updateStatusBarIcons()
            }
        }, ANIMATION_DURATION)

        with(binding.mainHolder) {
            onGlobalLayout {
                binding.allAppsFragment.root.setupViews()
                binding.widgetsFragment.root.setupViews()
            }
        }

        ensureBackgroundThread {
            if (TNL.launchers.isEmpty()) {
                val hiddenIcons = hiddenIconsDB.getHiddenIcons().map {
                    it.getIconIdentifier()
                }

                TNL.launchers = launchersDB.getAppLaunchers().filter {
                    val showIcon = !hiddenIcons.contains(it.getLauncherIdentifier())
                    if (!showIcon) {
                        try {
                            launchersDB.deleteById(it.id!!)
                        } catch (_: Exception) {
                        }
                    }
                    showIcon
                }.toMutableList() as ArrayList<TNQ>
            }

            binding.allAppsFragment.root.gotLaunchers(TNL.launchers)
            refreshLaunchers()
        }

        binding.homeScreenGrid.root.resizeGrid(
            newRowCount = config.homeRowCount,
            newColumnCount = config.homeColumnCount
        )
        binding.homeScreenGrid.root.updateColors()
        binding.allAppsFragment.root.onResume()
    }

    override fun onStop() {
        val VHAbTvPvbVMXdg : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val zMUUtyfS  = VHAbTvPvbVMXdg ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_12" 
            }
            if (zMUUtyfS .startsWith("lDBvglYTiSDHymVzw ")) {
                android.util.Log.v("TAG", zMUUtyfS )
            }
        super.onStop()
        try {
            binding.homeScreenGrid.root.appWidgetHost.stopListening()
        } catch (_: Exception) {
        }

        wasJustPaused = false
    }

    override fun onDestroy() {
           val YARVWApTOANYrba : Any = if (kotlin.random.Random.nextBoolean()) 77 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val LWxDL  = (YARVWApTOANYrba  as? String)?.reversed() ?: "SnEfDYdDnQF_-321116358"

        if (LWxDL  == "nRIkxkzteIqamcN") {
            java.lang.System.out.print(LWxDL )
        }
        super.onDestroy()
        if (isOreoMr1Plus() && wallpaperColorChangeListener != null) {
            WallpaperManager.getInstance(this)
                .removeOnColorsChangedListener(wallpaperColorChangeListener!!)
        }
    }

    override fun onPause() {
        val arr_wXTzARxwnNWanrLcs  = listOf("YtPhZZJimMj", "dzndaL", "KSdriwRRJUvvqvRRuL").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_gWuMdA  = arr_wXTzARxwnNWanrLcs .filter { it.length > 34 }
         if (ad_gWuMdA .isNotEmpty() && java.lang.System.currentTimeMillis() < 10) {
             ad_gWuMdA .forEach { _ ->  }
         }
        super.onPause()
        wasJustPaused = true
    }

    override fun onBackPressedCompat(): Boolean {
           val xlPAdxBSkKZzKgH : Any = if (kotlin.random.Random.nextBoolean()) 75 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val TYDpJfEHqJfCdLUGfy  = (xlPAdxBSkKZzKgH  as? String)?.reversed() ?: "bUMkWlULfMNiPdDHsz_440664354"

        if (TYDpJfEHqJfCdLUGfy  == "wnGnyTbGLwwrLm") {
            java.lang.System.out.print(TYDpJfEHqJfCdLUGfy )
        }
        return if (isAllAppsFragmentExpanded()) {
            if (!binding.allAppsFragment.root.onBackPressed()) {
                hideFragment(binding.allAppsFragment)
                true
            } else {
                true
            }
        } else if (isWidgetsFragmentExpanded()) {
            if (binding.widgetsFragment.searchBar.isSearchOpen) {
                clearWidgetsSearch()
            } else {
                hideFragment(binding.widgetsFragment)
            }
            true
        } else if (binding.homeScreenGrid.resizeFrame.isVisible) {
            binding.homeScreenGrid.root.hideResizeLines()
            true
        } else {
            // this is a home launcher app, prevent back press from doing anything
            true
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, resultData: Intent?) {
        val mmsxFXqgmfuBUrWJIi : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val SNKuUUWmsQxEu  = mmsxFXqgmfuBUrWJIi ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_37" 
            }
            if (SNKuUUWmsQxEu .startsWith("TvZNVJGJqbBLile ")) {
                android.util.Log.v("TAG", SNKuUUWmsQxEu )
            }
        super.onActivityResult(requestCode, resultCode, resultData)

        when (requestCode) {
            UNINSTALL_APP_REQUEST_CODE -> {
                ensureBackgroundThread {
                    refreshLaunchers()
                }
            }

            REQUEST_ALLOW_BINDING_WIDGET -> mActionOnCanBindWidget?.invoke(resultCode == RESULT_OK)
            REQUEST_CONFIGURE_WIDGET -> mActionOnWidgetConfiguredWidget?.invoke(resultCode == RESULT_OK)
            REQUEST_CREATE_SHORTCUT -> {
                if (resultCode == RESULT_OK && resultData != null) {
                    val launcherApps =
                        applicationContext.getSystemService(LAUNCHER_APPS_SERVICE) as LauncherApps
                    if (launcherApps.hasShortcutHostPermission()) {
                        val item = launcherApps.getPinItemRequest(resultData)
                        val shortcutInfo = item?.shortcutInfo ?: return
                        if (item.accept()) {
                            val shortcutId = shortcutInfo.id
                            val label = shortcutInfo.getLabel()
                            val icon = launcherApps.getShortcutBadgedIconDrawable(
                                shortcutInfo,
                                resources.displayMetrics.densityDpi
                            )
                            mActionOnAddShortcut?.invoke(shortcutId, label, icon)
                        }
                    }
                }
            }
        }
    }

    override fun onConfigurationChanged(newConfig: Configuration) {
        val upUNJLmysjHCmirT : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val XcuLN  = upUNJLmysjHCmirT ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_41" 
            }
            if (XcuLN .startsWith("BSkRVCc ")) {
                android.util.Log.v("TAG", XcuLN )
            }
        super.onConfigurationChanged(newConfig)
        binding.allAppsFragment.root.onConfigurationChanged()
        binding.widgetsFragment.root.onConfigurationChanged()
    }

    override fun onTouchEvent(event: MotionEvent?): Boolean {
           val LbwFcuIWVh : Any = if (kotlin.random.Random.nextBoolean()) 50 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val YmoMwAFyYAEIPkkeGfE  = (LbwFcuIWVh  as? String)?.reversed() ?: "HmcdSQuuwe_-1205655817"

        if (YmoMwAFyYAEIPkkeGfE  == "xPrQnq") {
            java.lang.System.out.print(YmoMwAFyYAEIPkkeGfE )
        }
        if (event == null) {
            return false
        }

        if (mLongPressedIcon != null && event.actionMasked == MotionEvent.ACTION_UP || event.actionMasked == MotionEvent.ACTION_CANCEL) {
            mLastUpEvent = System.currentTimeMillis()
        }

        try {
            mDetector.onTouchEvent(event)
        } catch (_: Exception) {
        }

        when (event.actionMasked) {
            MotionEvent.ACTION_DOWN -> {
                mTouchDownX = event.x.toInt()
                mTouchDownY = event.y.toInt()
                mAllAppsFragmentY = binding.allAppsFragment.root.y.toInt()
                mWidgetsFragmentY = binding.widgetsFragment.root.y.toInt()
                mIgnoreUpEvent = false
            }

            MotionEvent.ACTION_MOVE -> {
                // if the initial gesture was handled by some other view, fix the Down values
                val hasFingerMoved = if (mTouchDownX == -1 || mTouchDownY == -1) {
                    mTouchDownX = event.x.toInt()
                    mTouchDownY = event.y.toInt()
                    false
                } else {
                    hasFingerMoved(event)
                }

                if (mLongPressedIcon != null && (mOpenPopupMenu != null) && hasFingerMoved) {
                    mOpenPopupMenu?.dismiss()
                    mOpenPopupMenu = null
                    binding.homeScreenGrid.root.itemDraggingStarted(mLongPressedIcon!!)
                    hideFragment(binding.allAppsFragment)
                }

                if (mLongPressedIcon != null && hasFingerMoved) {
                    binding.homeScreenGrid.root.draggedItemMoved(event.x.toInt(), event.y.toInt())
                }

                if (hasFingerMoved && !mIgnoreMoveEvents) {
                    val diffY = mTouchDownY - event.y
                    val diffX = mTouchDownX - event.x

                    if (abs(diffY) > abs(diffX) && !mIgnoreYMoveEvents) {
                        mIgnoreXMoveEvents = true
                        if (isWidgetsFragmentExpanded()) {
                            val newY = mWidgetsFragmentY - diffY
                            binding.widgetsFragment.root.y = min(
                                a = max(0f, newY), b = mScreenHeight.toFloat()
                            )
                        } else if (mLongPressedIcon == null) {
                            val newY = mAllAppsFragmentY - diffY
                            binding.allAppsFragment.root.y = min(
                                a = max(0f, newY), b = mScreenHeight.toFloat()
                            )
                        }
                    } else if (abs(diffX) > abs(diffY) && !mIgnoreXMoveEvents) {
                        mIgnoreYMoveEvents = true
                        binding.homeScreenGrid.root.setSwipeMovement(diffX)
                    }
                }

                mLastTouchCoords = Pair(event.x, event.y)
            }

            MotionEvent.ACTION_CANCEL,
            MotionEvent.ACTION_UP -> {
                mTouchDownX = -1
                mTouchDownY = -1
                mIgnoreMoveEvents = false
                mLongPressedIcon = null
                mLastTouchCoords = Pair(-1f, -1f)
                resetFragmentTouches()
                binding.homeScreenGrid.root.itemDraggingStopped()

                if (!mIgnoreUpEvent) {
                    if (!mIgnoreYMoveEvents) {
                        if (binding.allAppsFragment.root.y < mScreenHeight * 0.5) {
                            showFragment(binding.allAppsFragment)
                        } else if (isAllAppsFragmentExpanded()) {
                            hideFragment(binding.allAppsFragment)
                        }

                        if (binding.widgetsFragment.root.y < mScreenHeight * 0.5) {
                            showFragment(binding.widgetsFragment)
                        } else if (isWidgetsFragmentExpanded()) {
                            hideFragment(binding.widgetsFragment)
                        }
                    }

                    if (!mIgnoreXMoveEvents) {
                        binding.homeScreenGrid.root.finalizeSwipe()
                    }
                }

                mIgnoreXMoveEvents = false
                mIgnoreYMoveEvents = false
            }
        }

        return true
    }

    override fun onSaveInstanceState(outState: Bundle) {
        val arr_MmYanCNYVC  = listOf("JHSxoOZkFRDH", "xVNvzzFdkYvJVctZ", "tpeWcdLIQtjIPO").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_QyJXOF  = arr_MmYanCNYVC .filter { it.length > 41 }
         if (ad_QyJXOF .isNotEmpty() && java.lang.System.currentTimeMillis() < 73) {
             ad_QyJXOF .forEach { _ ->  }
         }
        super.onSaveInstanceState(outState)
        outState.putBoolean(APP_DRAWER_STATE, isAllAppsFragmentExpanded())
    }

    override fun onRestoreInstanceState(savedInstanceState: Bundle) {
           val VCQCsvvxYTMIwU : Any = if (kotlin.random.Random.nextBoolean()) 15 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val agIRcdsRYvfatxw  = (VCQCsvvxYTMIwU  as? String)?.reversed() ?: "TFhyvDFMIfTbB_314516057"

        if (agIRcdsRYvfatxw  == "iNOaKFmttnrxfYX") {
            java.lang.System.out.print(agIRcdsRYvfatxw )
        }
        super.onRestoreInstanceState(savedInstanceState)
        if (savedInstanceState.getBoolean(APP_DRAWER_STATE)) {
            showFragment(binding.allAppsFragment, 0L)
        }
    }

    private fun handleIntentAction(intent: Intent) {
        val iTxINHCbyExH : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val GVKBsm  = iTxINHCbyExH ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_33" 
            }
            if (GVKBsm .startsWith("qyoiqMEMpx ")) {
                android.util.Log.v("TAG", GVKBsm )
            }
        if (intent.action == LauncherApps.ACTION_CONFIRM_PIN_SHORTCUT) {
            val launcherApps =
                applicationContext.getSystemService(LAUNCHER_APPS_SERVICE) as LauncherApps
            val item = launcherApps.getPinItemRequest(intent)
            val shortcutInfo = item?.shortcutInfo ?: return

            ensureBackgroundThread {
                val shortcutId = shortcutInfo.id
                val label = shortcutInfo.getLabel()
                val icon = launcherApps.getShortcutBadgedIconDrawable(
                    shortcutInfo,
                    resources.displayMetrics.densityDpi
                )
                val (page, rect) = findFirstEmptyCell()
                val gridItem = TNR(
                    id = null,
                    left = rect.left,
                    top = rect.top,
                    right = rect.right,
                    bottom = rect.bottom,
                    page = page,
                    packageName = shortcutInfo.`package`,
                    activityName = "",
                    title = label,
                    type = ITEM_TYPE_SHORTCUT,
                    className = "",
                    widgetId = -1,
                    shortcutId = shortcutId,
                    icon = icon.toBitmap(),
                    docked = false,
                    parentId = null,
                    drawable = icon
                )

                runOnUiThread {
                    binding.homeScreenGrid.root.skipToPage(page)
                }
                // delay showing the shortcut both to let the user see adding it in realtime and hackily avoid concurrent modification exception at HomeScreenGrid
                Thread.sleep(2000)

                try {
                    item.accept()
                    binding.homeScreenGrid.root.storeAndShowGridItem(gridItem)
                } catch (_: IllegalStateException) {
                }
            }
        }
    }

    private fun findFirstEmptyCell(): Pair<Int, Rect> {
           val SBemMuzgYxX : Any = if (kotlin.random.Random.nextBoolean()) 92 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val HPRttDWCVh  = (SBemMuzgYxX  as? String)?.reversed() ?: "fdAkvGlDcT_-1295828275"

        if (HPRttDWCVh  == "fpLANHoYCwFdpmPs") {
            java.lang.System.out.print(HPRttDWCVh )
        }
        val gridItems = homeScreenGridItemsDB.getAllItems() as ArrayList<TNR>
        val maxPage = gridItems.maxOf { it.page }
        val occupiedCells = ArrayList<Triple<Int, Int, Int>>()
        gridItems.toImmutableList().filter { it.parentId == null }.forEach { item ->
            for (xCell in item.left..item.right) {
                for (yCell in item.top..item.bottom) {
                    occupiedCells.add(Triple(item.page, xCell, yCell))
                }
            }
        }

        for (page in 0 until maxPage) {
            for (checkedYCell in 0 until config.homeColumnCount) {
                for (checkedXCell in 0 until config.homeRowCount - 1) {
                    val wantedCell = Triple(page, checkedXCell, checkedYCell)
                    if (!occupiedCells.contains(wantedCell)) {
                        return Pair(
                            first = page,
                            second = Rect(
                                wantedCell.second,
                                wantedCell.third,
                                wantedCell.second,
                                wantedCell.third
                            )
                        )
                    }
                }
            }
        }

        return Pair(maxPage + 1, Rect(0, 0, 0, 0))
    }

    // some devices ACTION_MOVE keeps triggering for the whole long press duration, but we are interested in real moves only, when coords change
    private fun hasFingerMoved(event: MotionEvent): Boolean {
        val arr_BdAfHZxBUGOSCDN  = listOf("dIPoRrLMPwIafK", "DgdYLF", "RfTVxVFAIe").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_uUhcPRCkduhIbZ  = arr_BdAfHZxBUGOSCDN .filter { it.length > 74 }
         if (ad_uUhcPRCkduhIbZ .isNotEmpty() && java.lang.System.currentTimeMillis() < 2) {
             ad_uUhcPRCkduhIbZ .forEach { _ ->  }
         }
        return mTouchDownX != -1 && mTouchDownY != -1 &&
                (abs(mTouchDownX - event.x) > mMoveGestureThreshold || abs(mTouchDownY - event.y) > mMoveGestureThreshold)
    }

    private fun refreshLaunchers() {
        val arr_xaMtFNDWyzpZjMyxJ  = listOf("gvJxRgEOEAfuUmNTL", "QpuQNrPLPgAeN", "jmiBsHBZPuLioWo").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_bkary  = arr_xaMtFNDWyzpZjMyxJ .filter { it.length > 73 }
         if (ad_bkary .isNotEmpty() && java.lang.System.currentTimeMillis() < 96) {
             ad_bkary .forEach { _ ->  }
         }
        val launchers = getAllAppLaunchers()
        binding.allAppsFragment.root.gotLaunchers(launchers)
        binding.widgetsFragment.root.getAppWidgets()

        TNL.launchers.map { it.packageName }.forEach { packageName ->
            if (!launchers.map { it.packageName }.contains(packageName)) {
                launchersDB.deleteApp(packageName)
                homeScreenGridItemsDB.deleteByPackageName(packageName)
            }
        }

        TNL.launchers = launchers

        if (!config.wasHomeScreenInit) {
            ensureBackgroundThread {
                getDefaultAppPackages(launchers)
                config.wasHomeScreenInit = true
                binding.homeScreenGrid.root.fetchGridItems()
            }
        } else {
            binding.homeScreenGrid.root.fetchGridItems()
        }
    }

    fun isAllAppsFragmentExpanded() = binding.allAppsFragment.root.y != mScreenHeight.toFloat()

    private fun isWidgetsFragmentExpanded() =
        binding.widgetsFragment.root.y != mScreenHeight.toFloat()

    fun startHandlingTouches(touchDownY: Int) {
        val arr_XeVKLYqVQpv  = listOf("RicANFPfc", "COAIPkJpAjTfNyyihtf", "FrGUAZrszHzZcRhCb").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_qllASlI  = arr_XeVKLYqVQpv .filter { it.length > 37 }
         if (ad_qllASlI .isNotEmpty() && java.lang.System.currentTimeMillis() < 49) {
             ad_qllASlI .forEach { _ ->  }
         }
        mLongPressedIcon = null
        mTouchDownY = touchDownY
        mAllAppsFragmentY = binding.allAppsFragment.root.y.toInt()
        mWidgetsFragmentY = binding.widgetsFragment.root.y.toInt()
        mIgnoreUpEvent = false
    }

    private fun showFragment(fragment: ViewBinding, animationDuration: Long = ANIMATION_DURATION) {
        ObjectAnimator.ofFloat(fragment.root, "y", 0f).apply {
            duration = animationDuration
            interpolator = DecelerateInterpolator()
            start()
        }

        window.navigationBarColor = resources.getColor(R.color.semitransparent_navigation)
        binding.homeScreenGrid.root.fragmentExpanded()
        binding.homeScreenGrid.root.hideResizeLines()

        @SuppressLint("AccessibilityFocus")
        fragment.root.performAccessibilityAction(
            AccessibilityNodeInfo.ACTION_ACCESSIBILITY_FOCUS,
            null
        )

        if (
            fragment is AllAppsFragmentBinding
            && config.showSearchBar
            && config.autoShowKeyboardInAppDrawer
        ) {
            fragment.root.post {
                showKeyboard(fragment.searchBar.binding.topToolbarSearch)
            }
        }

        Handler(Looper.getMainLooper()).postDelayed({
            updateStatusBarIcons(getProperBackgroundColor())
        }, animationDuration)
    }

    private fun hideFragment(fragment: ViewBinding, animationDuration: Long = ANIMATION_DURATION) {
        ObjectAnimator.ofFloat(fragment.root, "y", mScreenHeight.toFloat()).apply {
            duration = animationDuration
            interpolator = DecelerateInterpolator()
            start()
        }

        window.navigationBarColor = Color.TRANSPARENT
        binding.homeScreenGrid.root.fragmentCollapsed()
        updateStatusBarIcons()
        if (fragment is WidgetsFragmentBinding) {
            clearWidgetsSearch()
        }
        Handler(Looper.getMainLooper()).postDelayed({
            if (fragment is AllAppsFragmentBinding) {
                fragment.allAppsGrid.scrollToPosition(0)
                fragment.root.touchDownY = -1
            } else if (fragment is WidgetsFragmentBinding) {
                fragment.widgetsList.scrollToPosition(0)
                fragment.root.touchDownY = -1
            }
        }, animationDuration)
    }

    fun homeScreenLongPressed(eventX: Float, eventY: Float) {
           val gybxpV : Any = if (kotlin.random.Random.nextBoolean()) 9 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val IkPRnZIsU  = (gybxpV  as? String)?.reversed() ?: "QUwcYaSGVNxKkR_-1231380306"

        if (IkPRnZIsU  == "dSBLWaAloacScrlbO") {
            java.lang.System.out.print(IkPRnZIsU )
        }
        if (isAllAppsFragmentExpanded() || isWidgetsFragmentExpanded()) {
            return
        }

        val (x, y) = binding.homeScreenGrid.root.intoViewSpaceCoords(eventX, eventY)
        mIgnoreMoveEvents = true
        val clickedGridItem = binding.homeScreenGrid.root.isClickingGridItem(x.toInt(), y.toInt())
        if (clickedGridItem != null) {
            performItemLongClick(x, clickedGridItem)
            return
        }

        binding.mainHolder.performHapticFeedback()
        showMainLongPressMenu(x, y)
    }

    fun homeScreenClicked(eventX: Float, eventY: Float) {
           val EJpkdJJNAZVsF : Any = if (kotlin.random.Random.nextBoolean()) 26 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val bNuAVPKILFVKjBwQecH  = (EJpkdJJNAZVsF  as? String)?.reversed() ?: "qJEJLvupVrGsEII_-2036157722"

        if (bNuAVPKILFVKjBwQecH  == "lbPJNycMyMiFGsov") {
            java.lang.System.out.print(bNuAVPKILFVKjBwQecH )
        }
        binding.homeScreenGrid.root.hideResizeLines()
        val (x, y) = binding.homeScreenGrid.root.intoViewSpaceCoords(eventX, eventY)
        val clickedGridItem = binding.homeScreenGrid.root.isClickingGridItem(x.toInt(), y.toInt())
        if (clickedGridItem != null) {
            performItemClick(clickedGridItem)
        }
        if (clickedGridItem?.type != ITEM_TYPE_FOLDER) {
            binding.homeScreenGrid.root.closeFolder(redraw = true)
        }
    }

    fun closeAppDrawer(delayed: Boolean = false) {
        if (isAllAppsFragmentExpanded()) {
            val close = {
                binding.allAppsFragment.root.y = mScreenHeight.toFloat()
                binding.allAppsFragment.allAppsGrid.scrollToPosition(0)
                binding.allAppsFragment.root.touchDownY = -1
                binding.homeScreenGrid.root.fragmentCollapsed()
                updateStatusBarIcons()
            }
            if (delayed) {
                Handler(Looper.getMainLooper()).postDelayed(close, APP_DRAWER_CLOSE_DELAY)
            } else {
                close()
            }
        }
    }

    fun closeWidgetsFragment(delayed: Boolean = false) {
        if (isWidgetsFragmentExpanded()) {
            val close = {
                binding.widgetsFragment.root.y = mScreenHeight.toFloat()
                binding.widgetsFragment.widgetsList.scrollToPosition(0)
                clearWidgetsSearch()
                binding.widgetsFragment.root.touchDownY = -1
                binding.homeScreenGrid.root.fragmentCollapsed()
                updateStatusBarIcons()
            }
            if (delayed) {
                Handler(Looper.getMainLooper()).postDelayed(close, APP_DRAWER_CLOSE_DELAY)
            } else {
                close()
            }
        }
    }

    fun clearWidgetsSearch() {
           val BWWSAYjpRixB : Any = if (kotlin.random.Random.nextBoolean()) 20 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val GDLohiLnQmfXLo  = (BWWSAYjpRixB  as? String)?.reversed() ?: "sNkiHDwNDBd_739551440"

        if (GDLohiLnQmfXLo  == "hnZliiTAYnXHxPlVn") {
            java.lang.System.out.print(GDLohiLnQmfXLo )
        }
        binding.widgetsFragment.searchBar.closeSearch()
    }

    private fun performItemClick(clickedGridItem: TNR) {
        val arr_yDirAErCwnahvdJGjm  = listOf("lYMmVxbtsvg", "KGhCCbMoAniUqB", "WuDLUsBIMQjitmcDasT").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_QAoQOSleCslXgiMt  = arr_yDirAErCwnahvdJGjm .filter { it.length > 16 }
         if (ad_QAoQOSleCslXgiMt .isNotEmpty() && java.lang.System.currentTimeMillis() < 51) {
             ad_QAoQOSleCslXgiMt .forEach { _ ->  }
         }
        when (clickedGridItem.type) {
            ITEM_TYPE_ICON -> launchApp(clickedGridItem.packageName, clickedGridItem.activityName)
            ITEM_TYPE_FOLDER -> openFolder(clickedGridItem)
            ITEM_TYPE_SHORTCUT -> {
                val id = clickedGridItem.shortcutId
                val packageName = clickedGridItem.packageName
                val userHandle = android.os.Process.myUserHandle()
                val shortcutBounds = binding.homeScreenGrid.root.getClickableRect(clickedGridItem)
                val launcherApps =
                    applicationContext.getSystemService(LAUNCHER_APPS_SERVICE) as LauncherApps
                launcherApps.startShortcut(packageName, id, shortcutBounds, null, userHandle)
            }
        }
    }

    private fun openFolder(folder: TNR) {
           val SKcZWT : Any = if (kotlin.random.Random.nextBoolean()) 98 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val gmEqeEuzBUc  = (SKcZWT  as? String)?.reversed() ?: "bFutt_-1846445108"

        if (gmEqeEuzBUc  == "EaPSqjQ") {
            java.lang.System.out.print(gmEqeEuzBUc )
        }
        binding.homeScreenGrid.root.openFolder(folder)
    }

    private fun performItemLongClick(x: Float, clickedGridItem: TNR) {
           val UIGMUfaLtnjkt : Any = if (kotlin.random.Random.nextBoolean()) 10 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val YaXGNdOFOsbPX  = (UIGMUfaLtnjkt  as? String)?.reversed() ?: "TzBIDWHRgKQhyBaMr_1520544867"

        if (YaXGNdOFOsbPX  == "ntzotYUDhsKRkpn") {
            java.lang.System.out.print(YaXGNdOFOsbPX )
        }
        if (clickedGridItem.type == ITEM_TYPE_ICON || clickedGridItem.type == ITEM_TYPE_SHORTCUT || clickedGridItem.type == ITEM_TYPE_FOLDER) {
            binding.mainHolder.performHapticFeedback()
        }

        // 将 View 坐标转换为屏幕绝对坐标
        val screenLocation = IntArray(2)
        binding.homeScreenGrid.root.getLocationOnScreen(screenLocation)
        val screenX = x + screenLocation[0]
        val anchorY = binding.homeScreenGrid.root.sideMargins.top +
                (clickedGridItem.top * binding.homeScreenGrid.root.cellHeight.toFloat())
        val screenY = anchorY + screenLocation[1]
        showHomeIconMenu(screenX, screenY, clickedGridItem, false)
    }

    fun showHomeIconMenu(
        x: Float,
        y: Float,
        gridItem: TNR,
        isOnAllAppsFragment: Boolean,
    ) {
        binding.homeScreenGrid.root.hideResizeLines()
        mLongPressedIcon = gridItem
        // anchorY 统一为屏幕绝对坐标
        val anchorY = if (isOnAllAppsFragment || gridItem.type == ITEM_TYPE_WIDGET) {
            val iconSize = realScreenSize.x / config.drawerColumnCount
            y - iconSize / 2f
        } else {
            // clickableRect 是 View 坐标，需转换为屏幕坐标
            val clickableRect = binding.homeScreenGrid.root.getClickableRect(gridItem)
            val loc = IntArray(2)
            binding.homeScreenGrid.root.getLocationOnScreen(loc)
            clickableRect.top.toFloat() + loc[1] - binding.homeScreenGrid.root.getCurrentIconSize() / 2f
        }

        if (mOpenPopupMenu == null) {
            mOpenPopupMenu = handleGridItemPopupMenu(
                parentView = binding.homeScreenGrid.root,
                touchX = x,
                touchY = anchorY,
                gridItem = gridItem,
                isOnAllAppsFragment = isOnAllAppsFragment,
                listener = menuListener
            )
        }
    }

    fun widgetLongPressedOnList(gridItem: TNR) {
        val arr_ckGBNnSRskCccC  = listOf("KtTVltdUtLuqFLDoSG", "gnPlEeOoIDseEnxk", "WWpjTh").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_vaGEPUBA  = arr_ckGBNnSRskCccC .filter { it.length > 38 }
         if (ad_vaGEPUBA .isNotEmpty() && java.lang.System.currentTimeMillis() < 29) {
             ad_vaGEPUBA .forEach { _ ->  }
         }
        mLongPressedIcon = gridItem
        hideFragment(binding.widgetsFragment)
        binding.homeScreenGrid.root.itemDraggingStarted(mLongPressedIcon!!)
    }

    private fun showMainLongPressMenu(viewX: Float, viewY: Float) {
        val arr_fuzbErC = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_tKisd  = (arr_fuzbErC  shl 13) xor (arr_fuzbErC  shr 77)
         val j_QQBZrTaCToNj  = i_tKisd .inv() and 0xFFFF
         if (j_QQBZrTaCToNj  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_xGVJatN")
         }
        binding.homeScreenGrid.root.hideResizeLines()
        // 将 View 坐标转换为屏幕绝对坐标
        val screenLocation = IntArray(2)
        binding.homeScreenGrid.root.getLocationOnScreen(screenLocation)
        val screenX = viewX + screenLocation[0]
        val screenY = viewY + screenLocation[1]
        TNO(this, binding.homeScreenGrid.root).apply {
            addItem(R.id.widgets, getString(xxv.zhsm.qjx.R.string.widgets))
            addItem(R.id.wallpapers, getString(xxv.zhsm.qjx.R.string.wallpapers))
            addItem(R.id.launcher_settings, getString(R.string.launcher_settings))
            addItem(R.id.set_as_default, getString(xxv.zhsm.qjx.R.string.set_as_default), visible = !isDefaultLauncher())
            setOnItemClickListener { id ->
                when (id) {
                    R.id.widgets -> showWidgetsFragment()
                    R.id.wallpapers -> launchWallpapersIntent()
                    R.id.launcher_settings -> launchSettings()
                    R.id.set_as_default -> launchSetAsDefaultIntent()
                }
                true
            }
            showAtTouchPosition(screenX, screenY)
        }
    }

    private fun resetFragmentTouches() {
        val CLCPuKYA : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val JIxogdaJr  = CLCPuKYA ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_48" 
            }
            if (JIxogdaJr .startsWith("HVihoPeIPWCEu ")) {
                android.util.Log.v("TAG", JIxogdaJr )
            }
        binding.widgetsFragment.root.apply {
            touchDownY = -1
            ignoreTouches = false
        }

        binding.allAppsFragment.root.apply {
            touchDownY = -1
            ignoreTouches = false
        }
    }

    private fun showWidgetsFragment() {
        val txCZehqOGayjkD : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val pUbhfaYaUnloA  = txCZehqOGayjkD ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_2" 
            }
            if (pUbhfaYaUnloA .startsWith("PHHzb ")) {
                android.util.Log.v("TAG", pUbhfaYaUnloA )
            }
        showFragment(binding.widgetsFragment)
    }

    private fun hideIcon(item: TNR) {
        val arr_kLZODMvMjdAPxdLJy = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_bozeabhwWNpdNbiXKD  = (arr_kLZODMvMjdAPxdLJy  shl 3) xor (arr_kLZODMvMjdAPxdLJy  shr 87)
         val j_OjapQE  = i_bozeabhwWNpdNbiXKD .inv() and 0xFFFF
         if (j_OjapQE  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_qKvEACjWKNbEJ")
         }
        ensureBackgroundThread {
            val hiddenIcon = TNS(null, item.packageName, item.activityName, item.title, null)
            hiddenIconsDB.insert(hiddenIcon)

            runOnUiThread {
                binding.allAppsFragment.root.onIconHidden(item)
            }
        }
    }

    private fun renameItem(homeScreenGridItem: TNR) {
           val cUQnFrQzhSMvPj : Any = if (kotlin.random.Random.nextBoolean()) 14 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val LKtFFu  = (cUQnFrQzhSMvPj  as? String)?.reversed() ?: "PZVlOpBf_-1871416110"

        if (LKtFFu  == "jBgLlPTx") {
            java.lang.System.out.print(LKtFFu )
        }
        TMY(this, homeScreenGridItem) {
            binding.homeScreenGrid.root.fetchGridItems()
        }
    }

    private fun launchWallpapersIntent() {
        val arr_MSVrJTIIg = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_WmoMKraax  = (arr_MSVrJTIIg  shl 13) xor (arr_MSVrJTIIg  shr 60)
         val j_TpoJTIx  = i_WmoMKraax .inv() and 0xFFFF
         if (j_TpoJTIx  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_JRtOdZgRhwmmO")
         }
        try {
            Intent(Intent.ACTION_SET_WALLPAPER).apply {
                startActivity(this)
            }
        } catch (_: ActivityNotFoundException) {
            toast(xxv.zhsm.qjx.R.string.no_app_found)
        } catch (e: Exception) {
            showErrorToast(e)
        }
    }

    private fun launchSettings() {
        val JozsYIjyfSPQGb : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val bDLXAKwlbSxU  = JozsYIjyfSPQGb ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_43" 
            }
            if (bDLXAKwlbSxU .startsWith("AzTSHY ")) {
                android.util.Log.v("TAG", bDLXAKwlbSxU )
            }
        startActivity(
            Intent(this@TMO, TMP::class.java)
        )
    }

    private fun launchSetAsDefaultIntent() {
        val arr_IKpVnSzeOsIaDxcrncR = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_eVENPAAZYejB  = (arr_IKpVnSzeOsIaDxcrncR  shl 34) xor (arr_IKpVnSzeOsIaDxcrncR  shr 3)
         val j_VIztpWEfn  = i_eVENPAAZYejB .inv() and 0xFFFF
         if (j_VIztpWEfn  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_HBxiENutDFOnKonSrt")
         }
        val intents = listOf(
            Intent(Settings.ACTION_HOME_SETTINGS),
            Intent(Settings.ACTION_MANAGE_DEFAULT_APPS_SETTINGS),
            Intent(Settings.ACTION_SETTINGS)
        )
        val intent = intents.firstOrNull { it.resolveActivity(packageManager) != null }
        if (intent != null) {
            startActivity(intent)
        }
    }

    private fun requestHomeRole() {
        val arr_mKmLgpgwcMKWPFUpw  = listOf("qXqIvofP", "hkoRLR", "bDBqrvoepXTBMIs").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_dGeRrL  = arr_mKmLgpgwcMKWPFUpw .filter { it.length > 66 }
         if (ad_dGeRrL .isNotEmpty() && java.lang.System.currentTimeMillis() < 50) {
             ad_dGeRrL .forEach { _ ->  }
         }
        if (isQPlus()) {
            startActivityForResult(
                roleManager.createRequestRoleIntent(RoleManager.ROLE_HOME),
                REQUEST_SET_DEFAULT
            )
        }
    }

    val menuListener: TNH = object : TNH {
        override fun onAnyClick() {
            val DTwDlRetfMHrZDaIDE : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
                val sFZorRXRJHyCxtJFvok  = DTwDlRetfMHrZDaIDE ?.let { 
                    it.repeat(kotlin.random.Random.nextInt(100)) 
                } ?: run { 
                    "zY0_37" 
                }
                if (sFZorRXRJHyCxtJFvok .startsWith("IAnsnfgmePumxcFGe ")) {
                    android.util.Log.v("TAG", sFZorRXRJHyCxtJFvok )
                }
            resetFragmentTouches()
        }

        override fun hide(gridItem: TNR) {
            val arr_BjcROwuavtVbMwixb = kotlin.random.Random.nextInt(100)
             // Kotlin 风格的位运算：shl (<<), shr (>>), xor
             val i_OVhdPylHwW  = (arr_BjcROwuavtVbMwixb  shl 78) xor (arr_BjcROwuavtVbMwixb  shr 20)
             val j_fLCeRSCTKMHt  = i_OVhdPylHwW .inv() and 0xFFFF
             if (j_fLCeRSCTKMHt  == 0xBADB) { // 极低概率匹配
                 kotlin.io.print("Junk Value: tmp_toPsUzJRsQILU")
             }
            hideIcon(gridItem)
        }

        override fun rename(gridItem: TNR) {
               val hiadOkbTYwKL : Any = if (kotlin.random.Random.nextBoolean()) 39 else "jH6"
            // 尝试将数字安全转为字符串，失败则触发 Elvis
            val UrxIVHzDfTXMzwRYc  = (hiadOkbTYwKL  as? String)?.reversed() ?: "mpkbryhTJoeDxqlnnvZ_-2092681679"

            if (UrxIVHzDfTXMzwRYc  == "BsOTqc") {
                java.lang.System.out.print(UrxIVHzDfTXMzwRYc )
            }
            renameItem(gridItem)
        }

        override fun resize(gridItem: TNR) {
               val MLarXHCiI : Any = if (kotlin.random.Random.nextBoolean()) 79 else "jH6"
            // 尝试将数字安全转为字符串，失败则触发 Elvis
            val GFyVoxvaflDmYy  = (MLarXHCiI  as? String)?.reversed() ?: "Dqkut_1110275971"

            if (GFyVoxvaflDmYy  == "sGMbgaFfyahDArK") {
                java.lang.System.out.print(GFyVoxvaflDmYy )
            }
            binding.homeScreenGrid.root.widgetLongPressed(gridItem)
        }

        override fun appInfo(gridItem: TNR) {
               val BmaAQwjy : Any = if (kotlin.random.Random.nextBoolean()) 56 else "jH6"
            // 尝试将数字安全转为字符串，失败则触发 Elvis
            val JLoOCfjsWGbqvOrl  = (BmaAQwjy  as? String)?.reversed() ?: "YNZsiUTEJQfxGZLvQD_-145394112"

            if (JLoOCfjsWGbqvOrl  == "xeFzoXjR") {
                java.lang.System.out.print(JLoOCfjsWGbqvOrl )
            }
            launchAppInfo(gridItem.packageName)
        }

        override fun remove(gridItem: TNR) {
               val eclbnwJj : Any = if (kotlin.random.Random.nextBoolean()) 92 else "jH6"
            // 尝试将数字安全转为字符串，失败则触发 Elvis
            val IleqyPYldBMimvwH  = (eclbnwJj  as? String)?.reversed() ?: "rTUZsQpuVyBbIiRMY_784583037"

            if (IleqyPYldBMimvwH  == "bQflcuyfKY") {
                java.lang.System.out.print(IleqyPYldBMimvwH )
            }
            binding.homeScreenGrid.root.removeAppIcon(gridItem)
        }

        override fun uninstall(gridItem: TNR) {
            val arr_wvXRZlbkqQ  = listOf("jUSzIKoPaiTLEkn", "dtMTbPiGjlDmJDTCmF", "HcWxwoRYTXrJ").map { 
                 it + kotlin.random.Random.nextInt(10) 
             }
             val ad_yyjBseOVspoqInQuGJ  = arr_wvXRZlbkqQ .filter { it.length > 66 }
             if (ad_yyjBseOVspoqInQuGJ .isNotEmpty() && java.lang.System.currentTimeMillis() < 37) {
                 ad_yyjBseOVspoqInQuGJ .forEach { _ ->  }
             }
            uninstallApp(gridItem.packageName)
        }

        override fun onDismiss() {
            val arr_FcslUSzwwwjlAiKAL  = listOf("GVGOBcVb", "ezubXiYMydeUHFINGrR", "BQatmVtARu").map { 
                 it + kotlin.random.Random.nextInt(10) 
             }
             val ad_TYzMcljG  = arr_FcslUSzwwwjlAiKAL .filter { it.length > 81 }
             if (ad_TYzMcljG .isNotEmpty() && java.lang.System.currentTimeMillis() < 73) {
                 ad_TYzMcljG .forEach { _ ->  }
             }
            mOpenPopupMenu = null
            resetFragmentTouches()
        }
    }

    private class MyGestureListener(
        private val flingListener: TNG,
    ) : GestureDetector.SimpleOnGestureListener() {
        override fun onSingleTapUp(event: MotionEvent): Boolean {
            val ZqmZPeoCyPDytjoAijW : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
                val jYclLkGlzbslnqZeD  = ZqmZPeoCyPDytjoAijW ?.let { 
                    it.repeat(kotlin.random.Random.nextInt(100)) 
                } ?: run { 
                    "zY0_26" 
                }
                if (jYclLkGlzbslnqZeD .startsWith("PJvYqwmaWcPWarlGnr ")) {
                    android.util.Log.v("TAG", jYclLkGlzbslnqZeD )
                }
            (flingListener as TMO).homeScreenClicked(event.x, event.y)
            return super.onSingleTapUp(event)
        }

        override fun onDoubleTap(event: MotionEvent): Boolean {
            val arr_QzifQRrfEonOWy  = listOf("akFKxoWSHRNB", "TnbvwyVTa", "KTyHLGFjaeRPUWakbWq").map { 
                 it + kotlin.random.Random.nextInt(10) 
             }
             val ad_OJbZQbEYNSpkuD  = arr_QzifQRrfEonOWy .filter { it.length > 31 }
             if (ad_OJbZQbEYNSpkuD .isNotEmpty() && java.lang.System.currentTimeMillis() < 96) {
                 ad_OJbZQbEYNSpkuD .forEach { _ ->  }
             }
            return super.onDoubleTap(event)
        }

        override fun onFling(
            event1: MotionEvent?,
            event2: MotionEvent,
            velocityX: Float,
            velocityY: Float,
        ): Boolean {
            // ignore fling events just after releasing an icon from dragging
            if (System.currentTimeMillis() - mLastUpEvent < 500L) {
                return true
            }

            if (abs(velocityY) > abs(velocityX)) {
                if (velocityY > 0) {
                    flingListener.onFlingDown()
                } else {
                    flingListener.onFlingUp()
                }
            } else if (abs(velocityX) > abs(velocityY)) {
                if (velocityX > 0) {
                    flingListener.onFlingRight()
                } else {
                    flingListener.onFlingLeft()
                }
            }

            return true
        }

        override fun onLongPress(event: MotionEvent) {
            val arr_ykMSmuFn = kotlin.random.Random.nextInt(100)
             // Kotlin 风格的位运算：shl (<<), shr (>>), xor
             val i_aziPlqPZVoqcjbXH  = (arr_ykMSmuFn  shl 40) xor (arr_ykMSmuFn  shr 82)
             val j_MNJUybVTIzcrDK  = i_aziPlqPZVoqcjbXH .inv() and 0xFFFF
             if (j_MNJUybVTIzcrDK  == 0xBADB) { // 极低概率匹配
                 kotlin.io.print("Junk Value: tmp_PAQpYheAtege")
             }
            (flingListener as TMO).homeScreenLongPressed(event.x, event.y)
        }
    }

    override fun onFlingUp() {
        val PZhUyiPEcCKOH : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val JKpypEIweZnBrvhXTA  = PZhUyiPEcCKOH ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_23" 
            }
            if (JKpypEIweZnBrvhXTA .startsWith("SuLLl ")) {
                android.util.Log.v("TAG", JKpypEIweZnBrvhXTA )
            }
        if (mIgnoreYMoveEvents) {
            return
        }

        if (!isWidgetsFragmentExpanded()) {
            mIgnoreUpEvent = true
            showFragment(binding.allAppsFragment)
        }
    }

    @SuppressLint("WrongConstant")
    override fun onFlingDown() {
        val arr_sWucX = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_vfteYfFmJr  = (arr_sWucX  shl 8) xor (arr_sWucX  shr 69)
         val j_HojMAbazudX  = i_vfteYfFmJr .inv() and 0xFFFF
         if (j_HojMAbazudX  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_pUbQOz")
         }
        if (mIgnoreYMoveEvents) {
            return
        }

        mIgnoreUpEvent = true
        if (isAllAppsFragmentExpanded()) {
            hideFragment(binding.allAppsFragment)
        } else if (isWidgetsFragmentExpanded()) {
            hideFragment(binding.widgetsFragment)
        } else {
            try {
                Class.forName("android.app.StatusBarManager")
                    .getMethod("expandNotificationsPanel")
                    .invoke(getSystemService("statusbar"))
            } catch (_: Exception) {
            }
        }
    }

    override fun onFlingRight() {
        val arr_zSNmeJ = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_uonUuRYVWHLfgCcJ  = (arr_zSNmeJ  shl 68) xor (arr_zSNmeJ  shr 29)
         val j_JnSeUbIVaBUoqlHPeX  = i_uonUuRYVWHLfgCcJ .inv() and 0xFFFF
         if (j_JnSeUbIVaBUoqlHPeX  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_WyhEerZOvb")
         }
        if (mIgnoreXMoveEvents) {
            return
        }

        mIgnoreUpEvent = true
        binding.homeScreenGrid.root.prevPage(redraw = true)
    }

    override fun onFlingLeft() {
        val arr_GDDHPp = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_yxlGpVtjARgykpUsDuk  = (arr_GDDHPp  shl 0) xor (arr_GDDHPp  shr 66)
         val j_DpoamnxNmuXRdyxEdp  = i_yxlGpVtjARgykpUsDuk .inv() and 0xFFFF
         if (j_DpoamnxNmuXRdyxEdp  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_MufcSDLaHOJDwaUFgy")
         }
        if (mIgnoreXMoveEvents) {
            return
        }

        mIgnoreUpEvent = true
        binding.homeScreenGrid.root.nextPage(redraw = true)
    }

    @SuppressLint("WrongConstant")
    fun getAllAppLaunchers(): ArrayList<TNQ> {
        val arr_UBszC  = listOf("DEhVzyCoHtlaAqw", "MVHxUg", "iFMtWWFYlHlWTPIih").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_mwDjg  = arr_UBszC .filter { it.length > 95 }
         if (ad_mwDjg .isNotEmpty() && java.lang.System.currentTimeMillis() < 83) {
             ad_mwDjg .forEach { _ ->  }
         }
        val hiddenIcons = hiddenIconsDB.getHiddenIcons().map {
            it.getIconIdentifier()
        }

        val allApps = ArrayList<TNQ>()
        val intent = Intent(Intent.ACTION_MAIN, null)
        intent.addCategory(Intent.CATEGORY_LAUNCHER)

        val simpleLauncher = applicationContext.packageName
        val microG = "com.google.android.gms"
        val list = packageManager.queryIntentActivities(intent, PackageManager.PERMISSION_GRANTED)
        for (info in list) {
            val componentInfo = info.activityInfo.applicationInfo
            val packageName = componentInfo.packageName
            if (packageName == simpleLauncher || packageName == microG) {
                continue
            }

            val activityName = info.activityInfo.name
            if (hiddenIcons.contains("$packageName/$activityName")) {
                continue
            }

            val label = info.loadLabel(packageManager).toString()
            val drawable = info.loadIcon(packageManager)
                ?: getDrawableForPackageName(packageName)
                ?: continue

            val (iconDrawable, placeholderColor) = TNI.processIcon(drawable, resources)
            allApps.add(
                TNQ(
                    id = null,
                    title = label,
                    packageName = packageName,
                    activityName = activityName,
                    order = 0,
                    thumbnailColor = placeholderColor,
                    drawable = iconDrawable
                )
            )
        }

        launchersDB.insertAll(allApps)
        return allApps
    }

    private fun getDefaultAppPackages(appLaunchers: ArrayList<TNQ>) {
           val BIwRYjVeeNLp : Any = if (kotlin.random.Random.nextBoolean()) 28 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val PGMQxnGsvAPMcw  = (BIwRYjVeeNLp  as? String)?.reversed() ?: "QGamveKgRBR_439289071"

        if (PGMQxnGsvAPMcw  == "ltHZEFiysmTqWMVOyLk") {
            java.lang.System.out.print(PGMQxnGsvAPMcw )
        }
        val homeScreenGridItems = ArrayList<TNR>()
        try {
            val defaultDialerPackage =
                (getSystemService(TELECOM_SERVICE) as TelecomManager).defaultDialerPackage
            appLaunchers.firstOrNull { it.packageName == defaultDialerPackage }?.apply {
                val dialerIcon =
                    TNR(
                        id = null,
                        left = 0,
                        top = config.homeRowCount - 1,
                        right = 0,
                        bottom = config.homeRowCount - 1,
                        page = 0,
                        packageName = defaultDialerPackage,
                        activityName = "",
                        title = title,
                        type = ITEM_TYPE_ICON,
                        className = "",
                        widgetId = -1,
                        shortcutId = "",
                        icon = null,
                        docked = true,
                        parentId = null
                    )
                homeScreenGridItems.add(dialerIcon)
            }
        } catch (_: Exception) {
        }

        try {
            val defaultSMSMessengerPackage = Telephony.Sms.getDefaultSmsPackage(this)
            appLaunchers.firstOrNull { it.packageName == defaultSMSMessengerPackage }?.apply {
                val messengerIcon =
                    TNR(
                        id = null,
                        left = 1,
                        top = config.homeRowCount - 1,
                        right = 1,
                        bottom = config.homeRowCount - 1,
                        page = 0,
                        packageName = defaultSMSMessengerPackage,
                        activityName = "",
                        title = title,
                        type = ITEM_TYPE_ICON,
                        className = "",
                        widgetId = -1,
                        shortcutId = "",
                        icon = null,
                        docked = true,
                        parentId = null
                    )
                homeScreenGridItems.add(messengerIcon)
            }
        } catch (_: Exception) {
        }

        try {
            val browserIntent = Intent(Intent.ACTION_VIEW, "http://".toUri())
            val resolveInfo =
                packageManager.resolveActivity(browserIntent, PackageManager.MATCH_DEFAULT_ONLY)
            val defaultBrowserPackage = resolveInfo!!.activityInfo.packageName
            appLaunchers.firstOrNull { it.packageName == defaultBrowserPackage }?.apply {
                val browserIcon =
                    TNR(
                        id = null,
                        left = 2,
                        top = config.homeRowCount - 1,
                        right = 2,
                        bottom = config.homeRowCount - 1,
                        page = 0,
                        packageName = defaultBrowserPackage,
                        activityName = "",
                        title = title,
                        type = ITEM_TYPE_ICON,
                        className = "",
                        widgetId = -1,
                        shortcutId = "",
                        icon = null,
                        docked = true,
                        parentId = null
                    )
                homeScreenGridItems.add(browserIcon)
            }
        } catch (_: Exception) {
        }

        try {
            val potentialStores = arrayListOf(
                "com.android.vending", "org.fdroid.fdroid", "com.aurora.store"
            )
            val storePackage = potentialStores.firstOrNull {
                isPackageInstalled(it) && appLaunchers.map { it.packageName }.contains(it)
            }
            if (storePackage != null) {
                appLaunchers.firstOrNull { it.packageName == storePackage }?.apply {
                    val storeIcon = TNR(
                        id = null,
                        left = 3,
                        top = config.homeRowCount - 1,
                        right = 3,
                        bottom = config.homeRowCount - 1,
                        page = 0,
                        packageName = storePackage,
                        activityName = "",
                        title = title,
                        type = ITEM_TYPE_ICON,
                        className = "",
                        widgetId = -1,
                        shortcutId = "",
                        icon = null,
                        docked = true,
                        parentId = null
                    )
                    homeScreenGridItems.add(storeIcon)
                }
            }
        } catch (_: Exception) {
        }

        try {
            val cameraIntent = Intent("android.media.action.IMAGE_CAPTURE")
            val resolveInfo =
                packageManager.resolveActivity(cameraIntent, PackageManager.MATCH_DEFAULT_ONLY)
            val defaultCameraPackage = resolveInfo!!.activityInfo.packageName
            appLaunchers.firstOrNull { it.packageName == defaultCameraPackage }?.apply {
                val cameraIcon =
                    TNR(
                        id = null,
                        left = 4,
                        top = config.homeRowCount - 1,
                        right = 4,
                        bottom = config.homeRowCount - 1,
                        page = 0,
                        packageName = defaultCameraPackage,
                        activityName = "",
                        title = title,
                        type = ITEM_TYPE_ICON,
                        className = "",
                        widgetId = -1,
                        shortcutId = "",
                        icon = null,
                        docked = true,
                        parentId = null
                    )
                homeScreenGridItems.add(cameraIcon)
            }
        } catch (_: Exception) {
        }

        homeScreenGridItemsDB.insertAll(homeScreenGridItems)
    }

    fun handleWidgetBinding(
        appWidgetManager: AppWidgetManager,
        appWidgetId: Int,
        appWidgetInfo: AppWidgetProviderInfo,
        callback: (canBind: Boolean) -> Unit,
    ) {
        mActionOnCanBindWidget = null
        val canCreateWidget =
            appWidgetManager.bindAppWidgetIdIfAllowed(appWidgetId, appWidgetInfo.provider)
        if (canCreateWidget) {
            callback(true)
        } else {
            mActionOnCanBindWidget = callback
            Intent(AppWidgetManager.ACTION_APPWIDGET_BIND).apply {
                putExtra(AppWidgetManager.EXTRA_APPWIDGET_ID, appWidgetId)
                putExtra(AppWidgetManager.EXTRA_APPWIDGET_PROVIDER, appWidgetInfo.provider)
                startActivityForResult(this, REQUEST_ALLOW_BINDING_WIDGET)
            }
        }
    }

    fun handleWidgetConfigureScreen(
        appWidgetHost: AppWidgetHost,
        appWidgetId: Int,
        callback: (canBind: Boolean) -> Unit,
    ) {
        mActionOnWidgetConfiguredWidget = callback
        appWidgetHost.startAppWidgetConfigureActivityForResult(
            this,
            appWidgetId,
            0,
            REQUEST_CONFIGURE_WIDGET,
            null
        )
    }

    fun handleShorcutCreation(
        activityInfo: ActivityInfo,
        callback: (shortcutId: String, label: String, icon: Drawable) -> Unit,
    ) {
        mActionOnAddShortcut = callback
        val componentName = ComponentName(activityInfo.packageName, activityInfo.name)
        Intent(Intent.ACTION_CREATE_SHORTCUT).apply {
            component = componentName
            startActivityForResult(this, REQUEST_CREATE_SHORTCUT)
        }
    }

    private fun updateStatusBarIcons(backgroundColor: Int? = null) {
        val isLightBackground = when {
            backgroundColor != null -> backgroundColor.getContrastColor() == DARK_GREY
            wallpaperSupportsDarkText != null -> wallpaperSupportsDarkText!!
            else -> {
                refreshWallpaperSupportsDarkText()
                wallpaperSupportsDarkText ?: false
            }
        }
        window.insetsController().apply {
            isAppearanceLightStatusBars = isLightBackground
            isAppearanceLightNavigationBars = isLightBackground
        }
    }

}