package com.dalilksa.myawesomeandroidapplication

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

data class CategoryItem(
    val name: String,
    val logoRes: Int,
    val url: String
)

class CategoryAdapter(
    private val categories: MutableList<CategoryItem>,
    private val onItemClick: (CategoryItem) -> Unit
) : RecyclerView.Adapter<CategoryAdapter.VH>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_category_card, parent, false)
        return VH(v)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = categories[position]
        holder.bind(item)
        holder.itemView.setOnClickListener { onItemClick(item) }
    }

    override fun getItemCount(): Int = categories.size

    fun updateData(newList: List<CategoryItem>) {
        categories.clear()
        categories.addAll(newList)
        notifyDataSetChanged()
    }

    class VH(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val logo: ImageView = itemView.findViewById(R.id.card_logo)
        private val name: TextView = itemView.findViewById(R.id.card_name)
        fun bind(item: CategoryItem) {
            logo.setImageResource(item.logoRes)
            name.text = item.name
        }
    }
}
