package xxv.gyhp.lncty

import androidx.room.*
import xxv.dvg.nuld.TNS

@Dao
interface TNC {
    @Query("SELECT * FROM hidden_icons")
    fun getHiddenIcons(): List<TNS>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insert(hiddenIcon: TNS): Long

    @Delete
    fun removeHiddenIcons(icons: List<TNS>)
}
