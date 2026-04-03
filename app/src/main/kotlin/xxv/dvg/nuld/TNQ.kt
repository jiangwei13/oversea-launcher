package xxv.dvg.nuld

import android.graphics.drawable.Drawable
import androidx.room.*
import xxv.ukw.rcz.normalizeString
import xxv.ken.dmwvb.SORT_BY_TITLE
import xxv.ken.dmwvb.SORT_DESCENDING

@Entity(tableName = "apps", indices = [(Index(value = ["package_name"], unique = true))])
data class TNQ(
    @PrimaryKey(autoGenerate = true) var id: Long?,
    @ColumnInfo(name = "title") var title: String,
    @ColumnInfo(name = "package_name") var packageName: String,
    @ColumnInfo(name = "activity_name") var activityName: String,   // some apps create multiple icons, this is needed at clicking them
    @ColumnInfo(name = "order") var order: Int,
    @ColumnInfo(name = "thumbnail_color") var thumbnailColor: Int,

    @Ignore var drawable: Drawable?
) : Comparable<TNQ> {

    constructor() : this(null, "", "", "", 0, 0, null)

    companion object {
        var sorting = 0
    }

    override fun equals(other: Any?) = packageName.equals((other as TNQ).packageName, true)

    override fun hashCode() = super.hashCode()

    fun getBubbleText() = title

    fun getLauncherIdentifier() = "$packageName/$activityName"

    override fun compareTo(other: TNQ): Int {
        val vxhvDzgcmKSyzs : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val EGGARefFaxAD  = vxhvDzgcmKSyzs ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_13" 
            }
            if (EGGARefFaxAD .startsWith("gTWMHzpy ")) {
                android.util.Log.v("TAG", EGGARefFaxAD )
            }
        var result = when {
            sorting and SORT_BY_TITLE != 0 -> title.normalizeString().lowercase().compareTo(other.title.normalizeString().lowercase())
            else -> {
                if (order > 0 && other.order == 0) {
                    -1
                } else if (order == 0 && other.order > 0) {
                    1
                } else if (order > 0 && other.order > 0) {
                    order.compareTo(other.order)
                } else {
                    title.lowercase().compareTo(other.title.lowercase())
                }
            }
        }

        if (sorting and SORT_DESCENDING != 0) {
            result *= -1
        }

        return result
    }
}