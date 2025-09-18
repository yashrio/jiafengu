package com.jiafengu2026.main

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log
import android.os.Environment
import android.os.Build
import android.app.AlarmManager
import android.app.PendingIntent
import android.app.Service
import java.io.File
import java.io.FileWriter
import java.io.PrintWriter
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class BootReceiver : BroadcastReceiver() {
    companion object {
        private const val TAG = "BootReceiver"
        private const val LOG_FILE_NAME = "tauri_app_log.txt"
    }

    override fun onReceive(context: Context, intent: Intent) {
        logMessage(context, "Boot completed received, intent action: ${intent.action}")
        
        when (intent.action) {
            Intent.ACTION_BOOT_COMPLETED,
            "android.intent.action.QUICKBOOT_POWERON",
            "com.htc.intent.action.QUICKBOOT_POWERON" -> {
                logMessage(context, "Device boot completed, starting application")
                
                // 同时使用直接启动和延迟启动
                directStartApp(context)
                // 延迟启动应用，确保系统完全启动
                scheduleAppStart(context, 5000) // 5秒后启动
                
                logMessage(context, "Application start scheduled")
            }
            else -> {
                logMessage(context, "Received unexpected intent: ${intent.action}")
            }
        }
    }
    
    private fun scheduleAppStart(context: Context, delayMillis: Long) {
        try {
            // 创建启动Intent
            val startIntent = Intent(context, MainActivity::class.java)
            startIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            startIntent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
            startIntent.addFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP)
            
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                // Android 6.0及以上版本使用AlarmManager
                val pendingIntent = PendingIntent.getActivity(
                    context, 
                    0, 
                    startIntent, 
                    PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
                )
                
                val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
                val triggerTime = System.currentTimeMillis() + delayMillis
                alarmManager.setExactAndAllowWhileIdle(
                    AlarmManager.RTC_WAKEUP, 
                    triggerTime, 
                    pendingIntent
                )
                
                logMessage(context, "Scheduled app start with AlarmManager")
            } else {
                // 较低版本的Android使用Handler延迟启动
                val pendingIntent = PendingIntent.getActivity(
                    context, 
                    0, 
                    startIntent, 
                    PendingIntent.FLAG_UPDATE_CURRENT
                )
                
                val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
                val triggerTime = System.currentTimeMillis() + delayMillis
                alarmManager.setExact(
                    AlarmManager.RTC_WAKEUP, 
                    triggerTime, 
                    pendingIntent
                )
                
                logMessage(context, "Scheduled app start with AlarmManager (legacy)")
            }
        } catch (e: Exception) {
            logMessage(context, "Failed to schedule app start: ${e.message}")
            // 如果AlarmManager失败，直接启动
            directStartApp(context)
        }
    }
    
    private fun directStartApp(context: Context) {
        try {
            logMessage(context, "Directly starting application via service")
            
            // 使用前台服务启动应用
            val serviceIntent = Intent(context, BootStartService::class.java)
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                context.startForegroundService(serviceIntent)
            } else {
                context.startService(serviceIntent)
            }
            
            logMessage(context, "Application start service initiated")
        } catch (e: Exception) {
            logMessage(context, "Failed to start app via service: ${e.message}")
            // 如果服务启动失败，尝试直接启动Activity
            try {
                logMessage(context, "Falling back to direct activity start")
                val startIntent = Intent(context, MainActivity::class.java)
                startIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                startIntent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
                startIntent.addFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP)
                context.startActivity(startIntent)
                logMessage(context, "Application started directly as fallback")
            } catch (fallbackException: Exception) {
                logMessage(context, "Failed to start app directly: ${fallbackException.message}")
            }
        }
    }
    
    private fun logMessage(context: Context, message: String) {
        val timestamp = SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.getDefault()).format(Date())
        val logMessage = "[$timestamp] $message"
        
        // 输出到系统日志
        Log.d(TAG, logMessage)
        
        // 输出到文件
        try {
            val logDir = File(context.getExternalFilesDir(null), "logs")
            if (!logDir.exists()) {
                logDir.mkdirs()
            }
            
            val logFile = File(logDir, LOG_FILE_NAME)
            val writer = PrintWriter(FileWriter(logFile, true))
            writer.println(logMessage)
            writer.close()
        } catch (e: Exception) {
            Log.e(TAG, "Failed to write to log file", e)
        }
    }
}