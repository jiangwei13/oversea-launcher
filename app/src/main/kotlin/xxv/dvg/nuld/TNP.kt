package xxv.dvg.nuld

open class TNP(val widgets: ArrayList<TNT>) : TNU() {
    override fun getHashToCompare() = widgets.sumOf { it.getHashToCompare() }
}
