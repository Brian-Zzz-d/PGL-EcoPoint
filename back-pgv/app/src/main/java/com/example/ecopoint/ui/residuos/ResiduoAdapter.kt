package com.example.ecopoint.ui.residuos

import android.content.res.ColorStateList
import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.ecopoint.R
import com.example.ecopoint.data.model.Residuo

class ResiduoAdapter(
    private val alPulsar: (Residuo) -> Unit
) : ListAdapter<Residuo, ResiduoAdapter.VH>(Diff) {

    class VH(vista: View) : RecyclerView.ViewHolder(vista) {
        val nombre: TextView = vista.findViewById(R.id.tvNombre)
        val categoria: TextView = vista.findViewById(R.id.tvCategoria)
        val contenedor: TextView = vista.findViewById(R.id.tvContenedor)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val vista = LayoutInflater.from(parent.context).inflate(R.layout.item_residuo, parent, false)
        return VH(vista)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val r = getItem(position)
        holder.nombre.text = r.nombre
        holder.categoria.text = r.categoria
        holder.contenedor.text = r.contenedor
        holder.contenedor.backgroundTintList = ColorStateList.valueOf(colorContenedor(r.contenedor))
        holder.contenedor.setTextColor(
            if (r.contenedor.trim().equals("amarillo", ignoreCase = true)) Color.BLACK else Color.WHITE
        )
        holder.itemView.setOnClickListener { alPulsar(r) }
    }

    private fun colorContenedor(contenedor: String): Int = when (contenedor.trim().lowercase()) {
        "amarillo" -> Color.parseColor("#FBC02D")
        "azul" -> Color.parseColor("#1976D2")
        "verde" -> Color.parseColor("#2E7D32")
        "marrón", "marron" -> Color.parseColor("#6D4C41")
        "gris" -> Color.parseColor("#757575")
        else -> Color.parseColor("#9E9E9E")
    }

    object Diff : DiffUtil.ItemCallback<Residuo>() {
        override fun areItemsTheSame(a: Residuo, b: Residuo) = a.idResiduo == b.idResiduo
        override fun areContentsTheSame(a: Residuo, b: Residuo) = a == b
    }
}