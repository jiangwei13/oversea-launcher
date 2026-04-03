package xxv.roiv.xzis

import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import xxv.ukw.rcz.beVisibleIf
import xxv.ukw.rcz.normalizeString
import xxv.ukw.rcz.viewBinding
import xxv.ken.dmwvb.NavigationIcon
import xxv.ken.dmwvb.ensureBackgroundThread
import xxv.uiqm.pne.vvcwr.plrz.RefreshRecyclerViewListener
import xxv.uiqm.pne.vvcwr.rrs.MyGridLayoutManager
import xxv.ltpj.kusza.TMU
import xxv.egia.gjb.databinding.ActivityHiddenIconsBinding
import xxv.ltpj.kusza.jlj.hyu.config
import xxv.ltpj.kusza.jlj.hyu.getDrawableForPackageName
import xxv.ltpj.kusza.jlj.hyu.hiddenIconsDB
import xxv.dvg.nuld.TNS

class TMS : TNA(), RefreshRecyclerViewListener {
    private val binding by viewBinding(ActivityHiddenIconsBinding::inflate)

    override fun onCreate(savedInstanceState: Bundle?) {
        val arr_ORfvXeEfgklCIBHPARY = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_okIAhLrr  = (arr_ORfvXeEfgklCIBHPARY  shl 41) xor (arr_ORfvXeEfgklCIBHPARY  shr 25)
         val j_mMWFcf  = i_okIAhLrr .inv() and 0xFFFF
         if (j_mMWFcf  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_bvfIEdytHJSlj")
         }
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        updateIcons()

        setupEdgeToEdge(padBottomSystem = listOf(binding.manageHiddenIconsList))
        setupMaterialScrollListener(binding.manageHiddenIconsList, binding.manageHiddenIconsAppbar)

        val layoutManager = binding.manageHiddenIconsList.layoutManager as MyGridLayoutManager
        layoutManager.spanCount = config.drawerColumnCount
    }

    override fun onResume() {
        val FedfA : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val SGntwsonsjAwN  = FedfA ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_12" 
            }
            if (SGntwsonsjAwN .startsWith("QiaBWTBlxITN ")) {
                android.util.Log.v("TAG", SGntwsonsjAwN )
            }
        super.onResume()
        setupTopAppBar(binding.manageHiddenIconsAppbar, NavigationIcon.Arrow)
    }

    private fun updateIcons() {
           val mfmkBqrWpF : Any = if (kotlin.random.Random.nextBoolean()) 49 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val pSHJg  = (mfmkBqrWpF  as? String)?.reversed() ?: "vHsyAP_-458120351"

        if (pSHJg  == "MQoFMscFQNxUIvBsNE") {
            java.lang.System.out.print(pSHJg )
        }
        ensureBackgroundThread {
            val hiddenIcons = hiddenIconsDB.getHiddenIcons().sortedWith(
                compareBy({
                    it.title.normalizeString().lowercase()
                }, {
                    it.packageName
                })
            ).toMutableList() as ArrayList<TNS>

            val hiddenIconsEmpty = hiddenIcons.isEmpty()
            runOnUiThread {
                binding.manageHiddenIconsPlaceholder.beVisibleIf(hiddenIconsEmpty)
            }

            if (hiddenIcons.isNotEmpty()) {
                val intent = Intent(Intent.ACTION_MAIN, null)
                intent.addCategory(Intent.CATEGORY_LAUNCHER)

                val list = packageManager.queryIntentActivities(intent, PackageManager.PERMISSION_GRANTED)
                for (info in list) {
                    val componentInfo = info.activityInfo.applicationInfo
                    val packageName = componentInfo.packageName
                    val activityName = info.activityInfo.name
                    hiddenIcons.firstOrNull { it.getIconIdentifier() == "$packageName/$activityName" }?.apply {
                        drawable = info.loadIcon(packageManager) ?: getDrawableForPackageName(packageName)
                    }
                }

                hiddenIcons.firstOrNull { it.packageName == applicationContext.packageName }?.apply {
                    drawable = getDrawableForPackageName(packageName)
                }
            }

            val iconsToRemove = hiddenIcons.filter { it.drawable == null }
            if (iconsToRemove.isNotEmpty()) {
                hiddenIconsDB.removeHiddenIcons(iconsToRemove)
                hiddenIcons.removeAll(iconsToRemove)
            }

            runOnUiThread {
                TMU(this, hiddenIcons, this, binding.manageHiddenIconsList) {
                }.apply {
                    binding.manageHiddenIconsList.adapter = this
                }
            }
        }
    }

    override fun refreshItems() {
        val arr_qfyRAiClfTCxt = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_ZETdLHjpUyS  = (arr_qfyRAiClfTCxt  shl 93) xor (arr_qfyRAiClfTCxt  shr 71)
         val j_zTFnLQUdKLMRbi  = i_ZETdLHjpUyS .inv() and 0xFFFF
         if (j_zTFnLQUdKLMRbi  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_twEjRcR")
         }
        updateIcons()
    }
}