package com.dalilksa.myawesomeandroidapplication

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class WelcomeActivity : AppCompatActivity() {

    // لانشر طلب الإذن
    private val requestPermissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted ->
            // هنا ممكن تضيف أي تعامل لو وافق أو رفض
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_welcome)

        val title = findViewById<TextView>(R.id.welcome_title)
        val subtitle = findViewById<TextView>(R.id.welcome_subtitle)
        val continueBtn = findViewById<Button>(R.id.continue_button)

        title.text = "أهلاً بك في دليلي"
        subtitle.text = "تجربة سريعة للوصول إلى خدماتك المفضلة بسهولة وأمان."

        continueBtn.setOnClickListener {
            // طلب إذن الإشعارات إذا كان أندرويد 13+
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                if (ContextCompat.checkSelfPermission(
                        this,
                        Manifest.permission.POST_NOTIFICATIONS
                    ) != PackageManager.PERMISSION_GRANTED
                ) {
                    requestPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                }
            }

            // الانتقال لشاشة الأقسام بدل الشبكة
            startActivity(Intent(this, SectionsActivity::class.java))
            finish()
        }
    }
}
