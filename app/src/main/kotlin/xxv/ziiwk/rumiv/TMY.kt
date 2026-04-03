package xxv.ziiwk.rumiv

import android.app.Activity
import android.app.AlertDialog
import xxv.ukw.rcz.*
import xxv.ken.dmwvb.ensureBackgroundThread
import xxv.egia.gjb.databinding.DialogRenameItemBinding
import xxv.ltpj.kusza.jlj.hyu.homeScreenGridItemsDB
import xxv.dvg.nuld.TNR

class TMY(val activity: Activity, val item: TNR, val callback: () -> Unit) {

    init {
        val binding = DialogRenameItemBinding.inflate(activity.layoutInflater)
        val view = binding.root
        binding.renameItemEdittext.setText(item.title)

        activity.getAlertDialogBuilder()
            .setPositiveButton(xxv.zhsm.qjx.R.string.ok, null)
            .setNegativeButton(xxv.zhsm.qjx.R.string.cancel, null)
            .apply {
                activity.setupDialogStuff(view, this, xxv.zhsm.qjx.R.string.rename) { alertDialog ->
                    alertDialog.showKeyboard(binding.renameItemEdittext)
                    alertDialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener {
                        val newTitle = binding.renameItemEdittext.value
                        if (newTitle.isNotEmpty()) {
                            ensureBackgroundThread {
                                val result = activity.homeScreenGridItemsDB.updateItemTitle(newTitle, item.id!!)
                                if (result == 1) {
                                    callback()
                                    alertDialog.dismiss()
                                } else {
                                    activity.toast(xxv.zhsm.qjx.R.string.unknown_error_occurred)
                                }
                            }
                        } else {
                            activity.toast(xxv.zhsm.qjx.R.string.value_cannot_be_empty)
                        }
                    }
                }
            }
    }
}
