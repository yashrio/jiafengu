package com.jiafengu2026.main

import android.app.Service
import android.content.Intent
import android.os.IBinder
import android.util.Log
import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.os.Build
import androidx.core.app.NotificationCompat

class BootStartService : Service() {
    companion object {
        private const val TAG = "BootStartService"
        private const val CHANNEL_ID = "BootStartServiceChannel"
        private const val NOTIFICATION_ID = 1
    }

    override fun onCreate() {
        super.onCreate()
        Log.d(TAG, "BootStartService created")
        createNotificationChannel()
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        Log.d(TAG, "BootStartService started")
        
        // 显示前台服务通知
        val notification = createNotification()
        startForeground(NOTIFICATION_ID, notification)
        
        // 启动主Activity
        startMainActivity()
        
        // 服务不需要持续运行，启动后就停止
        stopSelf()
        
        return START_NOT_STICKY
    }

    override fun onBind(intent: Intent?): IBinder? {
        return null
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                "开机启动服务",
                NotificationManager.IMPORTANCE_LOW
            )
            val manager = getSystemService(NotificationManager::class.java)
            manager.createNotificationChannel(channel)
        }
    }

    private fun createNotification(): Notification {
        return NotificationCompat.Builder(this, CHANNEL_ID)
            .setContentTitle("应用正在启动")
            .setContentText("应用正在开机后自动启动")
            .setSmallIcon(android.R.drawable.ic_dialog_info) // 使用系统默认图标
            .build()
    }

    private fun startMainActivity() {
        try {
            val intent = Intent(this, MainActivity::class.java)
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
            intent.addFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP)
            startActivity(intent)
            Log.d(TAG, "Main activity started")
        } catch (e: Exception) {
            Log.e(TAG, "Failed to start main activity", e)
        }
    }
}