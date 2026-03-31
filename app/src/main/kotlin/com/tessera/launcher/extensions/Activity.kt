package com.tessera.launcher.extensions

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
import com.tessera.commons.extensions.showErrorToast
import com.tessera.launcher.R
import com.tessera.launcher.activities.SettingsActivity
import com.tessera.launcher.helpers.ITEM_TYPE_FOLDER
import com.tessera.launcher.helpers.ITEM_TYPE_ICON
import com.tessera.launcher.helpers.ITEM_TYPE_WIDGET
import com.tessera.launcher.helpers.UNINSTALL_APP_REQUEST_CODE
import com.tessera.launcher.interfaces.ItemMenuListener
import com.tessera.launcher.models.HomeScreenGridItem
import com.tessera.launcher.views.LauncherPopupMenu

fun Activity.launchApp(packageName: String, activityName: String) {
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
    Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
        data = Uri.fromParts("package", packageName, null)
        startActivity(this)
    }
}

fun Activity.canAppBeUninstalled(packageName: String): Boolean {
    return try {
        val applicationInfo = packageManager.getApplicationInfo(packageName, 0)
        (applicationInfo.flags and ApplicationInfo.FLAG_SYSTEM) == 0
    } catch (ignored: Exception) {
        false
    }
}

fun Activity.uninstallApp(packageName: String) {
    Intent(Intent.ACTION_DELETE).apply {
        data = Uri.fromParts("package", packageName, null)
        startActivityForResult(this, UNINSTALL_APP_REQUEST_CODE)
    }
}

fun Activity.handleGridItemPopupMenu(
    parentView: View,
    touchX: Float,
    touchY: Float,
    gridItem: HomeScreenGridItem,
    isOnAllAppsFragment: Boolean,
    listener: ItemMenuListener,
): LauncherPopupMenu {
    return LauncherPopupMenu(this, parentView).apply {
        // 主操作菜单项
        if (gridItem.type == ITEM_TYPE_ICON) {
            addItem(R.id.app_info, getString(R.string.app_info))
        }
        if (gridItem.type == ITEM_TYPE_ICON && isOnAllAppsFragment) {
            addItem(R.id.hide_icon, getString(com.tessera.commons.R.string.hide))
        }
        if (gridItem.type == ITEM_TYPE_WIDGET) {
            addItem(R.id.resize, getString(com.tessera.commons.R.string.resize))
        }
        if ((gridItem.type == ITEM_TYPE_ICON || gridItem.type == ITEM_TYPE_FOLDER) && !isOnAllAppsFragment) {
            addItem(R.id.rename, getString(com.tessera.commons.R.string.rename))
        }
        if (!isOnAllAppsFragment) {
            addItem(R.id.remove, getString(com.tessera.commons.R.string.remove))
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
