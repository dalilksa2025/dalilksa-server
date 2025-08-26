package com.dalilksa.myawesomeandroidapplication

import android.util.Log
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.asRequestBody
import java.io.File
import java.util.concurrent.TimeUnit

object NetworkUtils {

    private const val TAG = "NetworkUtils"

    /**
     * يرسل ملفاً إلى عنوان URL محدد للخادم.
     * @param file الملف الذي سيتم إرساله.
     * @param serverUrl عنوان URL الكامل للخادم (مثل "http://10.0.2.2:3000/upload" ).
     * @return `true` إذا كان الإرسال ناجحاً، و `false` إذا فشل.
     */
    fun sendFileToServer(file: File, serverUrl: String): Boolean {
        return try {
            // إعداد عميل HTTP مع تحديد مهلة زمنية للاتصال والقراءة والكتابة
            val client = OkHttpClient.Builder()
                .connectTimeout(30, TimeUnit.SECONDS) // مهلة الاتصال
                .writeTimeout(30, TimeUnit.SECONDS)   // مهلة الكتابة
                .readTimeout(30, TimeUnit.SECONDS)    // مهلة القراءة
                .build()

            // إنشاء جسم الطلب (Request Body) كـ Multipart/form-data
            // هذا النوع يسمح بإرسال ملفات مع بيانات أخرى
            val requestBody = MultipartBody.Builder()
                .setType(MultipartBody.FORM)
                .addFormDataPart(
                    "file", // هذا هو اسم الحقل الذي سيبحث عنه الخادم
                    file.name, // اسم الملف الأصلي
                    file.asRequestBody("application/octet-stream".toMediaTypeOrNull())
                )
                .build()

            // بناء الطلب (Request) بتحديد عنوان URL ونوع الطلب (POST) وإضافة الجسم
            val request = Request.Builder()
                .url(serverUrl)
                .post(requestBody)
                .build()

            // تنفيذ الطلب بشكل متزامن وانتظار الرد
            val response = client.newCall(request).execute()

            // التحقق مما إذا كان الرد ناجحاً (مثل رمز الحالة 200 OK)
            if (response.isSuccessful) {
                Log.d(TAG, "تم رفع الملف بنجاح إلى الخادم.")
                true
            } else {
                Log.e(TAG, "فشل رفع الملف، رمز الحالة: ${response.code}")
                false
            }

        } catch (e: Exception) {
            // في حالة حدوث أي خطأ (مثل عدم وجود اتصال بالإنترنت)، يتم تسجيله هنا
            Log.e(TAG, "حدث خطأ أثناء إرسال الملف", e)
            false
        }
    }
}
