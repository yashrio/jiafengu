package com.jiafengu2026.main

import android.os.Bundle
import android.view.KeyEvent
import android.util.Log
import android.os.Environment
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.provider.Settings
import androidx.core.content.ContextCompat
import java.io.File
import java.io.FileWriter
import java.io.PrintWriter
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import androidx.activity.enableEdgeToEdge

class MainActivity : TauriActivity() {
    companion object {
        private const val TAG = "TauriMainActivity"
        private const val LOG_FILE_NAME = "tauri_app_log.txt"
    }
    
    override fun onCreate(savedInstanceState: Bundle?) {
        logMessage("MainActivity onCreate started with intent: ${intent?.action}")
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        
        // 检查是否是开机启动
        checkIfBootStarted()
        
        // 请求电池优化白名单
        requestBatteryOptimizationExemption()
        
        logMessage("MainActivity onCreate completed")
    }
    
    override fun onStart() {
        super.onStart()
        logMessage("MainActivity onStart")
    }
    
    override fun onResume() {
        super.onResume()
        logMessage("MainActivity onResume")
    }
    
    override fun onPause() {
        logMessage("MainActivity onPause")
        super.onPause()
    }
    
    override fun onStop() {
        logMessage("MainActivity onStop")
        super.onStop()
    }
    
    // 添加对遥控器按键的支持
    override fun onKeyDown(keyCode: Int, event: KeyEvent?): Boolean {
        logMessage("Key down event: $keyCode")
        // 处理遥控器按键事件，确保应用在电视盒子上可以正常操作
        return when (keyCode) {
            KeyEvent.KEYCODE_DPAD_CENTER,
            KeyEvent.KEYCODE_ENTER,
            KeyEvent.KEYCODE_NUMPAD_ENTER -> {
                // 处理确定键
                logMessage("DPAD_CENTER or ENTER key pressed")
                true
            }
            else -> super.onKeyDown(keyCode, event)
        }
    }
    
    override fun onKeyUp(keyCode: Int, event: KeyEvent?): Boolean {
        logMessage("Key up event: $keyCode")
        return when (keyCode) {
            KeyEvent.KEYCODE_DPAD_CENTER,
            KeyEvent.KEYCODE_ENTER,
            KeyEvent.KEYCODE_NUMPAD_ENTER -> {
                // 处理确定键释放事件
                logMessage("DPAD_CENTER or ENTER key released")
                true
            }
            else -> super.onKeyUp(keyCode, event)
        }
    }
    
    private fun logMessage(message: String) {
        val timestamp = SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.getDefault()).format(Date())
        val logMessage = "[$timestamp] $message"
        
        // 输出到系统日志
        Log.d(TAG, logMessage)
        
        // 输出到文件
        try {
            val logDir = File(getExternalFilesDir(null), "logs")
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
    
    private fun checkIfBootStarted() {
        val intent = intent
        if (intent != null) {
            val action = intent.action
            if (action != null) {
                if (action == Intent.ACTION_BOOT_COMPLETED || 
                    action == "android.intent.action.QUICKBOOT_POWERON" ||
                    action == "com.htc.intent.action.QUICKBOOT_POWERON") {
                    logMessage("Application started via boot completion")
                    // 可以在这里添加开机启动后的特殊处理逻辑
                }
            }
        }
    }
    
    private fun requestBatteryOptimizationExemption() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            val packageName = packageName
            val pm = getSystemService(POWER_SERVICE) as android.os.PowerManager
            if (!pm.isIgnoringBatteryOptimizations(packageName)) {
                try {
                    val intent = Intent()
                    intent.action = Settings.ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS
                    intent.data = Uri.parse("package:$packageName")
                    startActivity(intent)
                    logMessage("Requested battery optimization exemption")
                } catch (e: Exception) {
                    logMessage("Failed to request battery optimization exemption: ${e.message}")
                }
            } else {
                logMessage("Already exempted from battery optimization")
            }
        }
    }
}