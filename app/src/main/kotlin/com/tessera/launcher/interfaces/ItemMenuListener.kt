package com.tessera.launcher.interfaces

import com.tessera.launcher.models.HomeScreenGridItem

interface ItemMenuListener {
    fun onAnyClick()
    fun hide(gridItem: HomeScreenGridItem)
    fun rename(gridItem: HomeScreenGridItem)
    fun resize(gridItem: HomeScreenGridItem)
    fun appInfo(gridItem: HomeScreenGridItem)
    fun remove(gridItem: HomeScreenGridItem)
    fun uninstall(gridItem: HomeScreenGridItem)
    fun onDismiss()
}

abstract class ItemMenuListenerAdapter : ItemMenuListener {
    override fun onAnyClick() = Unit
    override fun hide(gridItem: HomeScreenGridItem) = Unit
    override fun rename(gridItem: HomeScreenGridItem) = Unit
    override fun resize(gridItem: HomeScreenGridItem) = Unit
    override fun appInfo(gridItem: HomeScreenGridItem) = Unit
    override fun remove(gridItem: HomeScreenGridItem) = Unit
    override fun uninstall(gridItem: HomeScreenGridItem) = Unit
    override fun onDismiss() = Unit
}
