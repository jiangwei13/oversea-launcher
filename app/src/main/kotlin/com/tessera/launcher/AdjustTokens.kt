package com.tessera.launcher

import android.content.Context
import android.util.Log
import com.p.b.common.adjust.AjConstants

/**
 * Adjust Token 配置
 */
object AdjustTokens {
    fun initAdJustToken(context: Context) {
        // GP 渠道
        AjConstants.adjustAppToken = "2t7vl9zzgfwg"
        AjConstants.Login = ""
        AjConstants.Reg = ""
        AjConstants.topon_ilrd = "n4say1"
        AjConstants.ipu = "42y41l"
        AjConstants.arpu = "yyq45f"
        AjConstants.ipu_arpu = "stmeot"
        AjConstants.ipu_ecpm = "r4fdpi"
        AjConstants.ipu_arpu_ecpm = "sljzeg"
        AjConstants.blacklist = "70imt6"
        AjConstants.ad_request = "pkp4go"
        AjConstants.ad_filled = "v752hy"
        AjConstants.firebase_request = "3qwssu"
        AjConstants.firebase_success = "ave12u"
        AjConstants.adJust_attribution_request = "35lamy"
        AjConstants.adJust_attribution_success = ""
        AjConstants.activity_app = ""
        Log.d("AdjustTokens", "GP 渠道 Token 初始化完成")
    }
}
