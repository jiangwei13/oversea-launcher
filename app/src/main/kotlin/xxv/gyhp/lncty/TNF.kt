package xxv.gyhp.lncty

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import xxv.dvg.nuld.TNQ

@Dao
interface TNF {
    @Query("SELECT * FROM apps")
    fun getAppLaunchers(): List<TNQ>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insertAll(appLaunchers: List<TNQ>)

    @Query("DELETE FROM apps WHERE package_name = :packageName")
    fun deleteApp(packageName: String)

    @Query("DELETE FROM apps WHERE id = :id")
    fun deleteById(id: Long)
}
