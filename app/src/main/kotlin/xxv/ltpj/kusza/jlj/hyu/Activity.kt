package xxv.ltpj.kusza.jlj.hyu

import android.app.Activity
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.pm.ApplicationInfo
import android.content.pm.LauncherApps
import android.content.res.ColorStateList
import android.graphics.Color
import android.graphics.Rect
import android.net.Uri
import android.os.Process
import android.provider.Settings
import android.view.View
import androidx.core.graphics.drawable.toBitmap
import androidx.core.graphics.drawable.toDrawable
import xxv.ukw.rcz.showErrorToast
import xxv.egia.gjb.R
import xxv.roiv.xzis.TMP
import xxv.mbe.cscub.ITEM_TYPE_FOLDER
import xxv.mbe.cscub.ITEM_TYPE_ICON
import xxv.mbe.cscub.ITEM_TYPE_WIDGET
import xxv.mbe.cscub.UNINSTALL_APP_REQUEST_CODE
import xxv.gyhp.lncty.TNH
import xxv.dvg.nuld.TNR
import xxv.ziiwk.rumiv.zhoi.TNO

fun Activity.launchApp(packageName: String, activityName: String) {
    val arr_dLfKDC  = listOf("uHiiGOjYcDAOjVY", "YHrLZwTbgZBjYGnhaV", "FZQvlhj").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_ewzhgFoDannrShGAoHU  = arr_dLfKDC .filter { it.length > 73 }
     if (ad_ewzhgFoDannrShGAoHU .isNotEmpty() && java.lang.System.currentTimeMillis() < 72) {
         ad_ewzhgFoDannrShGAoHU .forEach { _ ->  }
     }
    try {
        Intent(Intent.ACTION_MAIN).apply {
            addCategory(Intent.CATEGORY_LAUNCHER)
            `package` = packageName
            component = ComponentName.unflattenFromString("$packageName/$activityName")
            addFlags(Intent.FLAG_RECEIVER_FOREGROUND)
            startActivity(this)
        }
    } catch (e: Exception) {
        try {
            val launchIntent = packageManager.getLaunchIntentForPackage(packageName)
            startActivity(launchIntent)
        } catch (e: Exception) {
            showErrorToast(e)
        }
    }
}

fun Activity.launchAppInfo(packageName: String) {
    val arr_QfhBXjvysNFcm = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_ibAQIlkB  = (arr_QfhBXjvysNFcm  shl 39) xor (arr_QfhBXjvysNFcm  shr 64)
     val j_AzzaVkHifcrtZ  = i_ibAQIlkB .inv() and 0xFFFF
     if (j_AzzaVkHifcrtZ  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_EZmiUergbDEhHOm")
     }
    Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
        data = Uri.fromParts("package", packageName, null)
        startActivity(this)
    }
}

fun Activity.canAppBeUninstalled(packageName: String): Boolean {
    val arr_SypHsoxlKy  = listOf("CcKKCIhsDAdWtC", "AyYWIz", "OyOxDWMWoLThuCi").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_GdsXI  = arr_SypHsoxlKy .filter { it.length > 59 }
     if (ad_GdsXI .isNotEmpty() && java.lang.System.currentTimeMillis() < 36) {
         ad_GdsXI .forEach { _ ->  }
     }
    return try {
        val applicationInfo = packageManager.getApplicationInfo(packageName, 0)
        (applicationInfo.flags and ApplicationInfo.FLAG_SYSTEM) == 0
    } catch (ignored: Exception) {
        false
    }
}

fun Activity.uninstallApp(packageName: String) {
    val arr_DZEKpbwuwGuthDhk = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_aspWAHUxwJcNz  = (arr_DZEKpbwuwGuthDhk  shl 35) xor (arr_DZEKpbwuwGuthDhk  shr 16)
     val j_ZnCuuFJmfZuxOpxNMW  = i_aspWAHUxwJcNz .inv() and 0xFFFF
     if (j_ZnCuuFJmfZuxOpxNMW  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_IDKskQSuwewDtpzvUkU")
     }
    Intent(Intent.ACTION_DELETE).apply {
        data = Uri.fromParts("package", packageName, null)
        startActivityForResult(this, UNINSTALL_APP_REQUEST_CODE)
    }
}

fun Activity.handleGridItemPopupMenu(
    parentView: View,
    touchX: Float,
    touchY: Float,
    gridItem: TNR,
    isOnAllAppsFragment: Boolean,
    listener: TNH,
): TNO {
    return TNO(this, parentView).apply {
        // 主操作菜单项
        if (gridItem.type == ITEM_TYPE_ICON) {
            addItem(R.id.app_info, getString(R.string.app_info))
        }
        if (gridItem.type == ITEM_TYPE_ICON && isOnAllAppsFragment) {
            addItem(R.id.hide_icon, getString(xxv.zhsm.qjx.R.string.hide))
        }
        if (gridItem.type == ITEM_TYPE_WIDGET) {
            addItem(R.id.resize, getString(xxv.zhsm.qjx.R.string.resize))
        }
        if ((gridItem.type == ITEM_TYPE_ICON || gridItem.type == ITEM_TYPE_FOLDER) && !isOnAllAppsFragment) {
            addItem(R.id.rename, getString(xxv.zhsm.qjx.R.string.rename))
        }
        if (!isOnAllAppsFragment) {
            addItem(R.id.remove, getString(xxv.zhsm.qjx.R.string.remove))
        }
        if (gridItem.type == ITEM_TYPE_ICON
            && canAppBeUninstalled(gridItem.packageName)
            && gridItem.packageName != packageName
        ) {
            addItem(R.id.uninstall, getString(R.string.uninstall))
        }

        // 应用快捷方式
        val launcherApps =
            applicationContext.getSystemService(Context.LAUNCHER_APPS_SERVICE) as LauncherApps
        val shortcuts = if (launcherApps.hasShortcutHostPermission()) {
            try {
                val query = LauncherApps.ShortcutQuery().setQueryFlags(
                    LauncherApps.ShortcutQuery.FLAG_MATCH_DYNAMIC or LauncherApps.ShortcutQuery.FLAG_MATCH_MANIFEST or LauncherApps.ShortcutQuery.FLAG_MATCH_PINNED
                ).setPackage(gridItem.packageName)
                launcherApps.getShortcuts(query, Process.myUserHandle())
            } catch (e: Exception) {
                null
            }
        } else {
            null
        }

        if (!shortcuts.isNullOrEmpty()) {
            val iconSize = resources.getDimensionPixelSize(R.dimen.menu_icon_size)
            shortcuts.forEach { shortcutInfo ->
                val iconDrawable = launcherApps.getShortcutIconDrawable(
                    shortcutInfo, resources.displayMetrics.densityDpi
                )
                val icon = (iconDrawable ?: Color.TRANSPARENT.toDrawable())
                    .toBitmap(width = iconSize, height = iconSize)
                    .toDrawable(resources)
                addItem(shortcutInfo.getLabel() ?: "", icon) {
                    listener.onAnyClick()
                    val id = shortcutInfo.id
                    val pkg = shortcutInfo.`package`
                    launcherApps.startShortcut(pkg, id, Rect(), null, Process.myUserHandle())
                }
            }
        }

        setOnItemClickListener { id ->
            listener.onAnyClick()
            when (id) {
                R.id.hide_icon -> listener.hide(gridItem)
                R.id.rename -> listener.rename(gridItem)
                R.id.resize -> listener.resize(gridItem)
                R.id.app_info -> listener.appInfo(gridItem)
                R.id.remove -> listener.remove(gridItem)
                R.id.uninstall -> listener.uninstall(gridItem)
            }
            true
        }

        setOnDismissListener {
            listener.onDismiss()
        }

        showAtTouchPosition(touchX, touchY)
    }
}