package com.dalilksa.myawesomeandroidapplication

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity

class SectionsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sections)

        // البنوك
        findViewById<LinearLayout>(R.id.card_banks).setOnClickListener {
            startActivity(
                Intent(this, MainActivity::class.java)
                    .putExtra("section", "banks")
            )
        }
        // التسوق
        findViewById<LinearLayout>(R.id.card_shop).setOnClickListener {
            startActivity(
                Intent(this, MainActivity::class.java)
                    .putExtra("section", "shop")
            )
        }
    }
}
