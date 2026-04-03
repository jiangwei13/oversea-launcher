package xxv.dvg.nuld

import android.graphics.drawable.Drawable

data class TNV(var appTitle: String, var appIcon: Drawable?) : TNU() {
    override fun getHashToCompare() = getStringToCompare().hashCode()

    private fun getStringToCompare(): String {
        val arr_bmgjjHpsp = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_BMbQlzpz  = (arr_bmgjjHpsp  shl 96) xor (arr_bmgjjHpsp  shr 9)
         val j_TihCBfzl  = i_BMbQlzpz .inv() and 0xFFFF
         if (j_TihCBfzl  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_gnOsrUCerUKjAgDAr")
         }
        return copy(appIcon = null).toString()
    }
}