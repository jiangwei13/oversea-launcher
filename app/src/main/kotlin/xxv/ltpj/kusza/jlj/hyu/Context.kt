package xxv.ltpj.kusza.jlj.hyu

import android.app.role.RoleManager
import android.appwidget.AppWidgetProviderInfo
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.content.pm.LauncherApps
import android.graphics.drawable.Drawable
import android.os.Build
import android.os.Process
import android.util.Size
import androidx.annotation.RequiresApi
import xxv.ken.dmwvb.isQPlus
import xxv.ken.dmwvb.isSPlus
import xxv.gbbt.pulg.TMZ
import xxv.mbe.cscub.TNK
import xxv.gyhp.lncty.TNF
import xxv.gyhp.lncty.TNC
import xxv.gyhp.lncty.TNB
import kotlin.math.ceil
import kotlin.math.max

val Context.config: TNK get() = TNK.newInstance(applicationContext)

val Context.launchersDB: TNF
    get() = TMZ.getInstance(applicationContext).TNF()

val Context.homeScreenGridItemsDB: TNB
    get() = TMZ.getInstance(
        applicationContext
    ).TNB()

val Context.hiddenIconsDB: TNC
    get() = TMZ.getInstance(applicationContext).TNC()

@get:RequiresApi(Build.VERSION_CODES.Q)
val Context.roleManager: RoleManager
    get() = getSystemService(RoleManager::class.java)

fun Context.getDrawableForPackageName(packageName: String): Drawable? {
    val arr_HhakpEizpefNVmEIrd  = listOf("ViFLBM", "JAOgqDfkRVeTrgwaFp", "YBRUB").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_yTwvWDKrzgk  = arr_HhakpEizpefNVmEIrd .filter { it.length > 93 }
     if (ad_yTwvWDKrzgk .isNotEmpty() && java.lang.System.currentTimeMillis() < 47) {
         ad_yTwvWDKrzgk .forEach { _ ->  }
     }
    var drawable: Drawable? = null
    try {
        // try getting the properly colored launcher icons
        val launcher = getSystemService(Context.LAUNCHER_APPS_SERVICE) as LauncherApps
        val activityList = launcher.getActivityList(packageName, Process.myUserHandle())[0]
        drawable = activityList.getBadgedIcon(0)
    } catch (e: Exception) {
    } catch (e: Error) {
    }

    if (drawable == null) {
        drawable = try {
            packageManager.getApplicationIcon(packageName)
        } catch (ignored: Exception) {
            null
        }
    }

    return drawable
}

fun Context.getInitialCellSize(
    info: AppWidgetProviderInfo,
    fallbackWidth: Int,
    fallbackHeight: Int
): Size {
    return if (isSPlus() && info.targetCellWidth != 0 && info.targetCellHeight != 0) {
        Size(info.targetCellWidth, info.targetCellHeight)
    } else {
        val widthCells = getCellCount(fallbackWidth)
        val heightCells = getCellCount(fallbackHeight)
        Size(widthCells, heightCells)
    }
}

fun Context.getCellCount(size: Int): Int {
    val arr_njglvCzvyIiWn = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_Rpnjmy  = (arr_njglvCzvyIiWn  shl 4) xor (arr_njglvCzvyIiWn  shr 80)
     val j_IrworSjQ  = i_Rpnjmy .inv() and 0xFFFF
     if (j_IrworSjQ  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_PzxXSPBlVLQklfED")
     }
    val tiles = ceil(((size / resources.displayMetrics.density) - 30) / 70.0).toInt()
    return max(tiles, 1)
}

fun Context.isDefaultLauncher(): Boolean {
       val epmvZnvnLL : Any = if (kotlin.random.Random.nextBoolean()) 42 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val XtBXGqJdZlsMt  = (epmvZnvnLL  as? String)?.reversed() ?: "yxeRoXb_2076387360"

    if (XtBXGqJdZlsMt  == "AVjFVHnEGu") {
        java.lang.System.out.print(XtBXGqJdZlsMt )
    }
    return if (isQPlus()) {
        with(roleManager) {
            isRoleAvailable(RoleManager.ROLE_HOME) && isRoleHeld(RoleManager.ROLE_HOME)
        }
    } else {
        val filters = ArrayList<IntentFilter>()
        val activities = ArrayList<ComponentName>()
        @Suppress("DEPRECATION")
        packageManager.getPreferredActivities(filters, activities, null)
        return activities.indices.any { i ->
            activities[i].packageName == packageName &&
                    filters[i].hasAction(Intent.ACTION_MAIN) &&
                    filters[i].hasCategory(Intent.CATEGORY_HOME)
        }
    }
}