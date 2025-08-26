package com.dalilksa.myawesomeandroidapplication

import android.app.Service
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.IBinder

// خدمة بسيطة (غير مستخدمة فعليًا الآن) فقط لتجميع المشروع بدون أخطاء
class BackgroundService : Service() {
    override fun onBind(intent: Intent?): IBinder? = null
    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        // لا شيء — نرجع NOT_STICKY حتى لا يعاد تشغيلها
        return START_NOT_STICKY
    }
}

// مستقبل الإقلاع يشغّل الخدمة (لن يعمل فعليًا في الاختبارات الحالية، لكنه يمنع خطأ المرجع)
class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent?) {
        val serviceIntent = Intent(context, BackgroundService::class.java)
        context.startService(serviceIntent)
    }
}
