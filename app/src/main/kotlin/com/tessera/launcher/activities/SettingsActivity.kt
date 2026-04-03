package com.tessera.launcher.activities

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import com.tessera.commons.dialogs.RadioGroupDialog
import com.tessera.commons.extensions.beVisibleIf
import com.tessera.commons.extensions.viewBinding
import com.tessera.commons.helpers.NavigationIcon
import com.tessera.commons.helpers.isTiramisuPlus
import com.tessera.commons.models.RadioItem
import com.tessera.launcher.R
import com.tessera.launcher.databinding.ActivitySettingsBinding
import com.tessera.launcher.extensions.config
import com.tessera.launcher.helpers.MAX_COLUMN_COUNT
import com.tessera.launcher.helpers.MAX_ROW_COUNT
import com.tessera.launcher.helpers.MIN_COLUMN_COUNT
import com.tessera.launcher.helpers.MIN_ROW_COUNT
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
    }

    private fun refreshMenuItems() {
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

    private fun setupTermsOfService() {
        binding.settingsTermsOfServiceHolder.setOnClickListener {
            Intent(this, WebViewActivity::class.java).apply {
                putExtra(WebViewActivity.EXTRA_URL, getString(R.string.brand_terms_of_service_url))
                putExtra(WebViewActivity.EXTRA_TITLE, getString(R.string.terms_of_service))
                startActivity(this)
            }
        }
    }

    private fun setupPrivacyPolicy() {
        binding.settingsPrivacyPolicyHolder.setOnClickListener {
            Intent(this, WebViewActivity::class.java).apply {
                putExtra(WebViewActivity.EXTRA_URL, getString(R.string.brand_privacy_policy_url))
                putExtra(WebViewActivity.EXTRA_TITLE, getString(R.string.privacy_policy))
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
