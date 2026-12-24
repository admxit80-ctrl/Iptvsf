package com.meu.iptv

import android.graphics.Color
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class CanalAdapter(
    private val canais: List<Canal>,
    private val onClick: (Canal) -> Unit
) : RecyclerView.Adapter<CanalAdapter.VH>() {

    class VH(val tv: TextView) : RecyclerView.ViewHolder(tv)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val tv = TextView(parent.context).apply {
            setPadding(40, 30, 40, 30)
            textSize = 18f
            setTextColor(Color.WHITE)
            setBackgroundColor(Color.parseColor("#1E1E1E"))
        }
        return VH(tv)
    }

    override fun onBindViewHolder(h: VH, pos: Int) {
        val c = canais[pos]
        h.tv.text = "[${c.grupo}] ${c.nome}"
        h.tv.setOnClickListener { onClick(c) }
    }

    override fun getItemCount() = canais.size
}
