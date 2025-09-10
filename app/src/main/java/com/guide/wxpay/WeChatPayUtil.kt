package com.guide.wxpay

import android.content.Context
import com.tencent.mm.opensdk.modelpay.PayReq
import com.tencent.mm.opensdk.openapi.IWXAPI
import com.tencent.mm.opensdk.openapi.WXAPIFactory

const val PARTNER_ID = "1473426802"
const val WX_APP_ID = "wx8397f8696b538317"

class WeChatPayUtil(context: Context) {

    private val wxApi: IWXAPI = WXAPIFactory.createWXAPI(context, WX_APP_ID).apply {
        registerApp(WX_APP_ID)
    }


    fun pay(prepayId: String, nonceStr: String, timeStamp: String, sign: String) {

        if (!wxApi.isWXAppInstalled) {
            return
        }

        PayReq().apply {
            appId = WX_APP_ID
            partnerId = PARTNER_ID
            this.prepayId = prepayId
            packageValue = "Sign=WXPay"
            this.nonceStr = nonceStr
            this.timeStamp = timeStamp
            this.sign = sign
            wxApi.sendReq(this)
        }

    }

}