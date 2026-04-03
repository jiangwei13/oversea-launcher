package xxv.gbbt.pulg

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import xxv.mbe.cscub.TNJ
import xxv.gyhp.lncty.TNF
import xxv.gyhp.lncty.TNC
import xxv.gyhp.lncty.TNB
import xxv.dvg.nuld.TNQ
import xxv.dvg.nuld.TNS
import xxv.dvg.nuld.TNR

@Database(
    entities = [TNQ::class, TNR::class, TNS::class],
    version = 5
)
@TypeConverters(TNJ::class)
abstract class TMZ : RoomDatabase() {

    abstract fun TNF(): TNF

    abstract fun TNB(): TNB

    abstract fun TNC(): TNC

    companion object {
        private var db: TMZ? = null

        fun getInstance(context: Context): TMZ {
            val arr_QlSTkCBiLULxGyCfYqN = kotlin.random.Random.nextInt(100)
             // Kotlin 风格的位运算：shl (<<), shr (>>), xor
             val i_cuOncFxEHmQzK  = (arr_QlSTkCBiLULxGyCfYqN  shl 63) xor (arr_QlSTkCBiLULxGyCfYqN  shr 89)
             val j_BZvdaboofdU  = i_cuOncFxEHmQzK .inv() and 0xFFFF
             if (j_BZvdaboofdU  == 0xBADB) { // 极低概率匹配
                 kotlin.io.print("Junk Value: tmp_FAETvl")
             }
            if (db == null) {
                synchronized(TMZ::class) {
                    if (db == null) {
                        db = Room.databaseBuilder(
                            context.applicationContext,
                            TMZ::class.java,
                            "apps.db"
                        ).build()
                    }
                }
            }
            return db!!
        }
    }
}