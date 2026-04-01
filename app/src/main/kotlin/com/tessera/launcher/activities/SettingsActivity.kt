package com.tessera.launcher.activities

import android.annotation.SuppressLint
import android.app.admin.DevicePolicyManager
import android.content.ComponentName
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import com.tessera.commons.dialogs.RadioGroupDialog
import com.tessera.commons.extensions.beVisibleIf
import com.tessera.commons.extensions.launchMoreAppsFromUsIntent
import com.tessera.commons.extensions.viewBinding
import com.tessera.commons.helpers.NavigationIcon
import com.tessera.commons.helpers.isTiramisuPlus
import com.tessera.commons.models.FAQItem
import com.tessera.commons.models.RadioItem
import com.tessera.launcher.BuildConfig
import com.tessera.launcher.R
import com.tessera.launcher.databinding.ActivitySettingsBinding
import com.tessera.launcher.extensions.config
import com.tessera.launcher.helpers.MAX_COLUMN_COUNT
import com.tessera.launcher.helpers.MAX_ROW_COUNT
import com.tessera.launcher.helpers.MIN_COLUMN_COUNT
import com.tessera.launcher.helpers.MIN_ROW_COUNT
import com.tessera.launcher.receivers.LockDeviceAdminReceiver
import java.util.Locale
import kotlin.system.exitProcess

class SettingsActivity : SimpleActivity() {

    private val binding by viewBinding(ActivitySettingsBinding::inflate)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        setupEdgeToEdge(padBottomSystem = listOf(binding.settingsNestedScrollview))
        setupMaterialScrollListener(binding.settingsNestedScrollview, binding.settingsAppbar)
        setupOptionsMenu()
    }

    override fun onResume() {
        super.onResume()
        setupTopAppBar(binding.settingsAppbar, NavigationIcon.Arrow)
        refreshMenuItems()

        setupCustomizeColors()
        setupUseEnglish()
        setupDoubleTapToLock()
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
    }

    private fun setupOptionsMenu() {
        binding.settingsToolbar.setOnMenuItemClickListener { menuItem ->
            when (menuItem.itemId) {
                R.id.about -> launchAbout()
                R.id.more_apps_from_us -> launchMoreAppsFromUsIntent()
                else -> return@setOnMenuItemClickListener false
            }
            return@setOnMenuItemClickListener true
        }
    }

    private fun refreshMenuItems() {
        binding.settingsToolbar.menu.apply {
            findItem(R.id.more_apps_from_us).isVisible =
                !resources.getBoolean(com.tessera.commons.R.bool.hide_google_relations)
        }
    }

    private fun setupCustomizeColors() {
        binding.settingsColorCustomizationHolder.setOnClickListener {
            startActivity(Intent(this, OloidCustomizationActivity::class.java))
        }
    }

    private fun setupUseEnglish() {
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

    private fun setupDoubleTapToLock() {
        val devicePolicyManager = getSystemService(DEVICE_POLICY_SERVICE) as DevicePolicyManager
        val isActive = devicePolicyManager.isAdminActive(
            ComponentName(this, LockDeviceAdminReceiver::class.java)
        )

        setupToggle(
            switchView = binding.settingsDoubleTapToLockSwitch,
            holderView = binding.settingsDoubleTapToLockHolder,
            initialState = isActive
        ) { checked ->
            if (!checked) {
                devicePolicyManager.removeActiveAdmin(
                    ComponentName(this, LockDeviceAdminReceiver::class.java)
                )
            } else {
                val intent = Intent(DevicePolicyManager.ACTION_ADD_DEVICE_ADMIN)
                intent.putExtra(
                    DevicePolicyManager.EXTRA_DEVICE_ADMIN,
                    ComponentName(this, LockDeviceAdminReceiver::class.java)
                )
                intent.putExtra(
                    DevicePolicyManager.EXTRA_ADD_EXPLANATION,
                    getString(R.string.lock_device_admin_hint)
                )
                startActivity(intent)
            }
        }
    }

    private fun setupOpenKeyboardOnAppDrawer() {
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
        setupToggle(
            switchView = binding.settingsCloseAppDrawerOnOtherAppSwitch,
            holderView = binding.settingsCloseAppDrawerOnOtherAppHolder,
            initialState = config.closeAppDrawer
        ) { checked ->
            config.closeAppDrawer = checked
        }
    }

    private fun setupDrawerColumnCount() {
        val currentColumnCount = config.drawerColumnCount
        binding.settingsDrawerColumnCount.text = currentColumnCount.toString()
        binding.settingsDrawerColumnCountHolder.setOnClickListener {
            val items = ArrayList<RadioItem>()
            for (i in 1..MAX_COLUMN_COUNT) {
                items.add(
                    RadioItem(
                        id = i,
                        title = resources.getQuantityString(
                            com.tessera.commons.R.plurals.column_counts, i, i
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
        setupToggle(
            switchView = binding.settingsShowDrawerAppLabelsSwitch,
            holderView = binding.settingsShowDrawerAppLabelsHolder,
            initialState = config.showDrawerAppLabels
        ) { checked ->
            config.showDrawerAppLabels = checked
        }
    }

    private fun setupHomeRowCount() {
        val currentRowCount = config.homeRowCount
        binding.settingsHomeScreenRowCount.text = currentRowCount.toString()
        binding.settingsHomeScreenRowCountHolder.setOnClickListener {
            val items = ArrayList<RadioItem>()
            for (i in MIN_ROW_COUNT..MAX_ROW_COUNT) {
                items.add(
                    RadioItem(
                        id = i,
                        title = resources.getQuantityString(
                            com.tessera.commons.R.plurals.row_counts, i, i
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
        val currentColumnCount = config.homeColumnCount
        binding.settingsHomeScreenColumnCount.text = currentColumnCount.toString()
        binding.settingsHomeScreenColumnCountHolder.setOnClickListener {
            val items = ArrayList<RadioItem>()
            for (i in MIN_COLUMN_COUNT..MAX_COLUMN_COUNT) {
                items.add(
                    RadioItem(
                        id = i,
                        title = resources.getQuantityString(
                            com.tessera.commons.R.plurals.column_counts, i, i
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
        binding.settingsLanguage.text = Locale.getDefault().displayLanguage
        binding.settingsLanguageHolder.beVisibleIf(isTiramisuPlus())
        binding.settingsLanguageHolder.setOnClickListener {
            launchChangeAppLanguageIntent()
        }
    }

    private fun setupManageHiddenIcons() {
        binding.settingsManageHiddenIconsHolder.setOnClickListener {
            startActivity(Intent(this, HiddenIconsActivity::class.java))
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

    private fun launchAbout() {
        val licenses = 0L
        val faqItems = ArrayList<FAQItem>()

        if (!resources.getBoolean(com.tessera.commons.R.bool.hide_google_relations)) {
            faqItems.add(
                FAQItem(
                    title = com.tessera.commons.R.string.faq_2_title_commons,
                    text = com.tessera.commons.R.string.faq_2_text_commons
                )
            )
            faqItems.add(
                FAQItem(
                    title = com.tessera.commons.R.string.faq_6_title_commons,
                    text = com.tessera.commons.R.string.faq_6_text_commons
                )
            )
        }

        startAboutActivity(
            appNameId = R.string.app_name,
            licenseMask = licenses,
            versionName = BuildConfig.VERSION_NAME,
            faqItems = faqItems,
            showFAQBeforeMail = true
        )
    }
}
