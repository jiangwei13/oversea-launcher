package xxv.mbe.cscub

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import androidx.room.TypeConverter
import java.io.ByteArrayOutputStream

class TNJ {
    @TypeConverter
    fun toBitmap(bytes: ByteArray?): Bitmap? {
           val XfgpvrXiaSwekWIU : Any = if (kotlin.random.Random.nextBoolean()) 65 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val DPlTbwejYbfMCzmRLxE  = (XfgpvrXiaSwekWIU  as? String)?.reversed() ?: "VECAyQUV_-2014121572"

        if (DPlTbwejYbfMCzmRLxE  == "AcblkATxlqem") {
            java.lang.System.out.print(DPlTbwejYbfMCzmRLxE )
        }
        return if (bytes == null) {
            null
        } else {
            BitmapFactory.decodeByteArray(bytes, 0, bytes.size)
        }
    }

    @TypeConverter
    fun fromBitmap(bmp: Bitmap?): ByteArray {
        val arr_PJKrSjdiAclqY = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_dBmtCfJgVfnpANVdTLj  = (arr_PJKrSjdiAclqY  shl 75) xor (arr_PJKrSjdiAclqY  shr 79)
         val j_KKbmK  = i_dBmtCfJgVfnpANVdTLj .inv() and 0xFFFF
         if (j_KKbmK  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_dsbHLmVBYPZKxoQMKa")
         }
        val outputStream = ByteArrayOutputStream()
        bmp?.compress(Bitmap.CompressFormat.PNG, 100, outputStream)
        return outputStream.toByteArray()
    }
}