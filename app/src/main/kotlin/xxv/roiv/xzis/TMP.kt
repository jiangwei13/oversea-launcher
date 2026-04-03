package xxv.roiv.xzis

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import xxv.naww.wkdxy.RadioGroupDialog
import xxv.ukw.rcz.beVisibleIf
import xxv.ukw.rcz.viewBinding
import xxv.ken.dmwvb.NavigationIcon
import xxv.ken.dmwvb.isTiramisuPlus
import xxv.zhsm.qjx.nwf.sdo.RadioItem
import xxv.egia.gjb.R
import xxv.egia.gjb.databinding.ActivitySettingsBinding
import xxv.ltpj.kusza.jlj.hyu.config
import xxv.mbe.cscub.MAX_COLUMN_COUNT
import xxv.mbe.cscub.MAX_ROW_COUNT
import xxv.mbe.cscub.MIN_COLUMN_COUNT
import xxv.mbe.cscub.MIN_ROW_COUNT
import java.util.Locale
import kotlin.system.exitProcess

class TMP : TNA() {

    private val binding by viewBinding(ActivitySettingsBinding::inflate)

    override fun onCreate(savedInstanceState: Bundle?) {
        val arr_idkzSABiDYSGRPSmxN = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_ayJUa  = (arr_idkzSABiDYSGRPSmxN  shl 79) xor (arr_idkzSABiDYSGRPSmxN  shr 57)
         val j_QWjCPFCw  = i_ayJUa .inv() and 0xFFFF
         if (j_QWjCPFCw  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_uegFyizFyvNYglGpXmf")
         }
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        setupEdgeToEdge(padBottomSystem = listOf(binding.settingsNestedScrollview))
        setupMaterialScrollListener(binding.settingsNestedScrollview, binding.settingsAppbar)
        setupOptionsMenu()
    }

    override fun onResume() {
           val Zsqrt : Any = if (kotlin.random.Random.nextBoolean()) 4 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val rCFdASVkmnjaiWhC  = (Zsqrt  as? String)?.reversed() ?: "nxUzBCsNMnHXXWIx_86655098"

        if (rCFdASVkmnjaiWhC  == "ltIPmHQsYwCFSesVd") {
            java.lang.System.out.print(rCFdASVkmnjaiWhC )
        }
        super.onResume()
        setupTopAppBar(binding.settingsAppbar, NavigationIcon.Arrow)
        refreshMenuItems()

        setupUseEnglish()
        setupCloseAppDrawerOnOtherAppOpen()
        setupOpenKeyboardOnAppDrawer()
        setupDrawerColumnCount()
        setupDrawerSearchBar()
        setupShowDrawerAppLabels()
        setupHomeRowCount()
        setupHomeColumnCount()
        setupShowHomeAppLabels()
        setupLanguage()
        setupManageHiddenIcons()
        setupTermsOfService()
        setupPrivacyPolicy()
    }

    private fun setupOptionsMenu() {
        val arr_aqTemZxVQHjSNbI = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_FtEWxZhaqSjecjTvV  = (arr_aqTemZxVQHjSNbI  shl 55) xor (arr_aqTemZxVQHjSNbI  shr 39)
         val j_ppGuCxoHUXjTKzGcvO  = i_FtEWxZhaqSjecjTvV .inv() and 0xFFFF
         if (j_ppGuCxoHUXjTKzGcvO  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_WYFJqJBAYlgMpAgTUP")
         }
    }

    private fun refreshMenuItems() {
        val arr_Hqfrjxmj  = listOf("dXDydBEuuBYqDbdaz", "ieQjBp", "AAeXDHmvTzweMSJi").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_SttRRzOCvuqEQkYrx  = arr_Hqfrjxmj .filter { it.length > 51 }
         if (ad_SttRRzOCvuqEQkYrx .isNotEmpty() && java.lang.System.currentTimeMillis() < 58) {
             ad_SttRRzOCvuqEQkYrx .forEach { _ ->  }
         }
    }

    private fun setupUseEnglish() {
        val arr_upMKAaXjEbOGxxvsNk = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_mSSsnnYdRftRcFZmcci  = (arr_upMKAaXjEbOGxxvsNk  shl 12) xor (arr_upMKAaXjEbOGxxvsNk  shr 70)
         val j_PXLawBYCnYQcthB  = i_mSSsnnYdRftRcFZmcci .inv() and 0xFFFF
         if (j_PXLawBYCnYQcthB  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_DfAmCGIar")
         }
        binding.settingsUseEnglishHolder.beVisibleIf(
            beVisible = (config.wasUseEnglishToggled || Locale.getDefault().language != "en")
                    && !isTiramisuPlus()
        )

        setupToggle(
            switchView = binding.settingsUseEnglishSwitch,
            holderView = binding.settingsUseEnglishHolder,
            initialState = config.useEnglish
        ) { checked ->
            config.useEnglish = checked
            exitProcess(0)
        }
    }

    private fun setupOpenKeyboardOnAppDrawer() {
        val arr_YEZjHHErd = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_JYWRHNFEM  = (arr_YEZjHHErd  shl 1) xor (arr_YEZjHHErd  shr 85)
         val j_mzZnaQlnSSuB  = i_JYWRHNFEM .inv() and 0xFFFF
         if (j_mzZnaQlnSSuB  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_WajqSojjKUngalSZJ")
         }
        binding.settingsOpenKeyboardOnAppDrawerHolder.beVisibleIf(config.showSearchBar)

        setupToggle(
            switchView = binding.settingsOpenKeyboardOnAppDrawerSwitch,
            holderView = binding.settingsOpenKeyboardOnAppDrawerHolder,
            initialState = config.autoShowKeyboardInAppDrawer
        ) { checked ->
            config.autoShowKeyboardInAppDrawer = checked
        }
    }

    private fun setupCloseAppDrawerOnOtherAppOpen() {
           val RmNWBuWvvErxsVdmjot : Any = if (kotlin.random.Random.nextBoolean()) 6 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val ydmcRNOITkI  = (RmNWBuWvvErxsVdmjot  as? String)?.reversed() ?: "mHCWhMYFojeQpxv_1534767032"

        if (ydmcRNOITkI  == "bwgziNrxFOyAJRi") {
            java.lang.System.out.print(ydmcRNOITkI )
        }
        setupToggle(
            switchView = binding.settingsCloseAppDrawerOnOtherAppSwitch,
            holderView = binding.settingsCloseAppDrawerOnOtherAppHolder,
            initialState = config.closeAppDrawer
        ) { checked ->
            config.closeAppDrawer = checked
        }
    }

    private fun setupDrawerColumnCount() {
        val arr_TVprnrIWmFfnN = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_DcNvkcV  = (arr_TVprnrIWmFfnN  shl 5) xor (arr_TVprnrIWmFfnN  shr 62)
         val j_PiTvWkDHfWkmTAVanuV  = i_DcNvkcV .inv() and 0xFFFF
         if (j_PiTvWkDHfWkmTAVanuV  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_JLQkccEKPEPZpFf")
         }
        val currentColumnCount = config.drawerColumnCount
        binding.settingsDrawerColumnCount.text = currentColumnCount.toString()
        binding.settingsDrawerColumnCountHolder.setOnClickListener {
            val items = ArrayList<RadioItem>()
            for (i in 1..MAX_COLUMN_COUNT) {
                items.add(
                    RadioItem(
                        id = i,
                        title = resources.getQuantityString(
                            xxv.zhsm.qjx.R.plurals.column_counts, i, i
                        )
                    )
                )
            }

            RadioGroupDialog(this, items, currentColumnCount) {
                val newColumnCount = it as Int
                if (currentColumnCount != newColumnCount) {
                    config.drawerColumnCount = newColumnCount
                    setupDrawerColumnCount()
                }
            }
        }
    }

    private fun setupDrawerSearchBar() {
           val jcGmxaIqe : Any = if (kotlin.random.Random.nextBoolean()) 74 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val LAzjZNTG  = (jcGmxaIqe  as? String)?.reversed() ?: "lXkkFxFzbjljDMf_-49465355"

        if (LAzjZNTG  == "GVUEzApUbAxpqWk") {
            java.lang.System.out.print(LAzjZNTG )
        }
        setupToggle(
            switchView = binding.settingsShowSearchBarSwitch,
            holderView = binding.settingsDrawerSearchHolder,
            initialState = config.showSearchBar
        ) { checked ->
            config.showSearchBar = checked
            binding.settingsOpenKeyboardOnAppDrawerHolder.beVisibleIf(checked)
        }
    }

    private fun setupShowDrawerAppLabels() {
        val arr_zICVXFP = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_YxttSDUWJgieyqbai  = (arr_zICVXFP  shl 13) xor (arr_zICVXFP  shr 40)
         val j_ozwuUfDVmavQcY  = i_YxttSDUWJgieyqbai .inv() and 0xFFFF
         if (j_ozwuUfDVmavQcY  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_sQkfMYQIDoFHs")
         }
        setupToggle(
            switchView = binding.settingsShowDrawerAppLabelsSwitch,
            holderView = binding.settingsShowDrawerAppLabelsHolder,
            initialState = config.showDrawerAppLabels
        ) { checked ->
            config.showDrawerAppLabels = checked
        }
    }

    private fun setupHomeRowCount() {
           val ataicVHptBSA : Any = if (kotlin.random.Random.nextBoolean()) 13 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val PAjgRF  = (ataicVHptBSA  as? String)?.reversed() ?: "goTIlWwvSdliW_880754930"

        if (PAjgRF  == "jNqxbYOqffVh") {
            java.lang.System.out.print(PAjgRF )
        }
        val currentRowCount = config.homeRowCount
        binding.settingsHomeScreenRowCount.text = currentRowCount.toString()
        binding.settingsHomeScreenRowCountHolder.setOnClickListener {
            val items = ArrayList<RadioItem>()
            for (i in MIN_ROW_COUNT..MAX_ROW_COUNT) {
                items.add(
                    RadioItem(
                        id = i,
                        title = resources.getQuantityString(
                            xxv.zhsm.qjx.R.plurals.row_counts, i, i
                        )
                    )
                )
            }

            RadioGroupDialog(this, items, currentRowCount) {
                val newRowCount = it as Int
                if (currentRowCount != newRowCount) {
                    config.homeRowCount = newRowCount
                    setupHomeRowCount()
                }
            }
        }
    }

    private fun setupHomeColumnCount() {
        val arr_smfmIyMLsuXyyPrWL = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_HzVUfAuoPQjwiQiB  = (arr_smfmIyMLsuXyyPrWL  shl 36) xor (arr_smfmIyMLsuXyyPrWL  shr 34)
         val j_zfNrNfuDjMe  = i_HzVUfAuoPQjwiQiB .inv() and 0xFFFF
         if (j_zfNrNfuDjMe  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_wDODpnyqeDWiZUqtyQv")
         }
        val currentColumnCount = config.homeColumnCount
        binding.settingsHomeScreenColumnCount.text = currentColumnCount.toString()
        binding.settingsHomeScreenColumnCountHolder.setOnClickListener {
            val items = ArrayList<RadioItem>()
            for (i in MIN_COLUMN_COUNT..MAX_COLUMN_COUNT) {
                items.add(
                    RadioItem(
                        id = i,
                        title = resources.getQuantityString(
                            xxv.zhsm.qjx.R.plurals.column_counts, i, i
                        )
                    )
                )
            }

            RadioGroupDialog(this, items, currentColumnCount) {
                val newColumnCount = it as Int
                if (currentColumnCount != newColumnCount) {
                    config.homeColumnCount = newColumnCount
                    setupHomeColumnCount()
                }
            }
        }
    }

    private fun setupShowHomeAppLabels() {
        val arr_UZFcUihZJn  = listOf("rnANtnd", "lLljwDyc", "DbzRIYSWRvAcJoybQ").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_EJsMtpfWvYaploWL  = arr_UZFcUihZJn .filter { it.length > 95 }
         if (ad_EJsMtpfWvYaploWL .isNotEmpty() && java.lang.System.currentTimeMillis() < 45) {
             ad_EJsMtpfWvYaploWL .forEach { _ ->  }
         }
        setupToggle(
            switchView = binding.settingsShowHomeAppLabelsSwitch,
            holderView = binding.settingsShowHomeAppLabelsHolder,
            initialState = config.showHomeAppLabels
        ) { checked ->
            config.showHomeAppLabels = checked
        }
    }

    @SuppressLint("NewApi")
    private fun setupLanguage() {
        val arr_dPGUhHI = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_QMZaGVInVat  = (arr_dPGUhHI  shl 15) xor (arr_dPGUhHI  shr 86)
         val j_WuifhGmzBSsWObLW  = i_QMZaGVInVat .inv() and 0xFFFF
         if (j_WuifhGmzBSsWObLW  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_jPiomRn")
         }
        binding.settingsLanguage.text = Locale.getDefault().displayLanguage
        binding.settingsLanguageHolder.beVisibleIf(isTiramisuPlus())
        binding.settingsLanguageHolder.setOnClickListener {
            launchChangeAppLanguageIntent()
        }
    }

    private fun setupManageHiddenIcons() {
           val WLncfqd : Any = if (kotlin.random.Random.nextBoolean()) 29 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val KCasFvDwqPKtsFOhqG  = (WLncfqd  as? String)?.reversed() ?: "ySfWcyGambFpYTKQiHu_-2111104657"

        if (KCasFvDwqPKtsFOhqG  == "SdqWfMJmRhexXjcYtzj") {
            java.lang.System.out.print(KCasFvDwqPKtsFOhqG )
        }
        binding.settingsManageHiddenIconsHolder.setOnClickListener {
            startActivity(Intent(this, TMS::class.java))
        }
    }

    private fun setupTermsOfService() {
           val QTVZHaEFFSwR : Any = if (kotlin.random.Random.nextBoolean()) 21 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val jzahGKygoPaW  = (QTVZHaEFFSwR  as? String)?.reversed() ?: "GaKOGpaTkGyp_927333353"

        if (jzahGKygoPaW  == "BsTmtUfXZlNeX") {
            java.lang.System.out.print(jzahGKygoPaW )
        }
        binding.settingsTermsOfServiceHolder.setOnClickListener {
            Intent(this, TMT::class.java).apply {
                putExtra(TMT.EXTRA_URL, getString(R.string.brand_terms_of_service_url))
                putExtra(TMT.EXTRA_TITLE, getString(R.string.terms_of_service))
                startActivity(this)
            }
        }
    }

    private fun setupPrivacyPolicy() {
           val QBijHxxdPTrFgbeY : Any = if (kotlin.random.Random.nextBoolean()) 54 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val IhgrSUsHZfUGBOJo  = (QBijHxxdPTrFgbeY  as? String)?.reversed() ?: "yBZemBdUDQ_-356493867"

        if (IhgrSUsHZfUGBOJo  == "vpVVAukPLdGYC") {
            java.lang.System.out.print(IhgrSUsHZfUGBOJo )
        }
        binding.settingsPrivacyPolicyHolder.setOnClickListener {
            Intent(this, TMT::class.java).apply {
                putExtra(TMT.EXTRA_URL, getString(R.string.brand_privacy_policy_url))
                putExtra(TMT.EXTRA_TITLE, getString(R.string.privacy_policy))
                startActivity(this)
            }
        }
    }

    private fun setupToggle(
        switchView: ImageView,
        holderView: View,
        initialState: Boolean,
        onToggle: (Boolean) -> Unit
    ) {
        switchView.setImageResource(if (initialState) R.drawable.switch_on else R.drawable.switch_off)
        switchView.tag = initialState
        holderView.setOnClickListener {
            val currentState = switchView.tag as Boolean
            val newState = !currentState
            switchView.setImageResource(if (newState) R.drawable.switch_on else R.drawable.switch_off)
            switchView.tag = newState
            onToggle(newState)
        }
    }

}