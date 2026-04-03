package xxv.ltpj.kusza.jlj

import android.content.Context
import android.util.AttributeSet
import android.widget.RelativeLayout
import androidx.viewbinding.ViewBinding
import xxv.roiv.xzis.TMO

abstract class TMX<BINDING : ViewBinding>(
    context: Context,
    attributeSet: AttributeSet
) : RelativeLayout(context, attributeSet) {
    protected var activity: TMO? = null
    protected lateinit var binding: BINDING

    abstract fun setupFragment(activity: TMO)
}
