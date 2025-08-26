package com.dalilksa.myawesomeandroidapplication

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var adapter: CategoryAdapter

    // بيانات البنوك
    private val bankItems = listOf(
        CategoryItem("الراجحي", R.drawable.logo_alrajhi, "https://www.alrajhibank.com.sa/ar"),
        CategoryItem("الأهلي", R.drawable.logo_alahli, "https://www.alahli.com/ar-sa/Pages/RB-NCB.aspx"),
        CategoryItem("البلاد", R.drawable.logo_albilad, "https://www.bankalbilad.com/ar/personal/Pages/default.aspx"),
        CategoryItem("الإنماء", R.drawable.logo_alinma, "https://www.alinma.com/wps/portal/alinma/"),
        CategoryItem("الرياض", R.drawable.logo_riyad, "https://www.riyadbank.com/ar"),
        CategoryItem("ساب", R.drawable.logo_sabb, "https://www.sabb.com/ar/personal/Pages/default.aspx"),
    )

    // بيانات التسوق
    private val shopItems = listOf(
        CategoryItem("أمازون السعودية", R.drawable.logo_amazon, "https://www.amazon.sa"),
        CategoryItem("نون", R.drawable.logo_noon, "https://www.noon.com/saudi-ar"),
        CategoryItem("علي بابا", R.drawable.logo_alibaba, "https://arabic.alibaba.com"),
        CategoryItem("علي إكسبريس", R.drawable.logo_aliexpress, "https://best.aliexpress.com/?lan=ar"),
        CategoryItem("اكسترا", R.drawable.logo_extra, "https://www.extra.com/ar-sa/"),
        CategoryItem("شي إن", R.drawable.logo_shein, "https://ar.shein.com")
    )

    private var currentSource: List<CategoryItem> = emptyList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val recycler = findViewById<RecyclerView>(R.id.home_grid)
        val searchView = findViewById<SearchView>(R.id.search_view)

        val section = intent.getStringExtra("section")
        currentSource = when (section) {
            "banks" -> bankItems
            "shop"  -> shopItems
            else    -> bankItems + shopItems
        }

        // ✅ هنا الإصلاح: تحويل القائمة إلى MutableList للـ Adapter
        adapter = CategoryAdapter(currentSource.toMutableList()) { item ->
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(item.url)))
        }

        recycler.layoutManager = GridLayoutManager(this, 2)
        recycler.adapter = adapter

        // البحث داخل نفس القسم المعروض
        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                filterList(query)
                return true
            }
            override fun onQueryTextChange(newText: String?): Boolean {
                filterList(newText)
                return true
            }
        })

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        title = when (section) {
            "banks" -> "البنوك"
            "shop"  -> "التسوق"
            else    -> "الأقسام"
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }

    private fun filterList(query: String?) {
        if (query.isNullOrBlank()) {
            adapter.updateData(currentSource)
            return
        }
        val tokens = query.trim().split("\\s+".toRegex()).filter { it.isNotEmpty() }
        val filtered = currentSource.filter { item ->
            tokens.any { tk -> item.name.contains(tk, ignoreCase = true) }
        }
        adapter.updateData(filtered)
    }
}
