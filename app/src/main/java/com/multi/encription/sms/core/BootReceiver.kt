
package com.multi.encription.sms.core

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log
import com.multi.encription.sms.service.SmsGatewayService
import com.multi.encription.sms.utils.ConfigManager

class BootReceiver : BroadcastReceiver() {

    companion object {
        private const val TAG = "BootReceiver"
    }

    override fun onReceive(context: Context, intent: Intent) {

        if (intent.action != Intent.ACTION_BOOT_COMPLETED) {
            return
        }

        Log.i(TAG, "Device boot completed")

        try {
            val configManager = ConfigManager(context)

            if (configManager.isServerEnabled) {
                Log.i(TAG, "Starting SMS Gateway automatically")
                SmsGatewayService.startService(context)
            } else {
                Log.i(TAG, "SMS Gateway is disabled in settings")
            }

        } catch (e: Exception) {
            Log.e(TAG, "Automatic gateway startup failed", e)
        }
    }
}
