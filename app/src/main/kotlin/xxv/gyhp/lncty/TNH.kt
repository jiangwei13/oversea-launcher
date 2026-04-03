package xxv.gyhp.lncty

import xxv.dvg.nuld.TNR

interface TNH {
    fun onAnyClick()
    fun hide(gridItem: TNR)
    fun rename(gridItem: TNR)
    fun resize(gridItem: TNR)
    fun appInfo(gridItem: TNR)
    fun remove(gridItem: TNR)
    fun uninstall(gridItem: TNR)
    fun onDismiss()
}

abstract class ItemMenuListenerAdapter : TNH {
    override fun onAnyClick() = Unit
    override fun hide(gridItem: TNR) = Unit
    override fun rename(gridItem: TNR) = Unit
    override fun resize(gridItem: TNR) = Unit
    override fun appInfo(gridItem: TNR) = Unit
    override fun remove(gridItem: TNR) = Unit
    override fun uninstall(gridItem: TNR) = Unit
    override fun onDismiss() = Unit
}
