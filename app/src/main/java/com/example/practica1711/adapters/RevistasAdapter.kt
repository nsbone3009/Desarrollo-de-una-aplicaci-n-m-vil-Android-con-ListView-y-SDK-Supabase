package com.example.practica1711.adapters

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import com.bumptech.glide.Glide
import com.example.practica1711.R
import com.example.practica1711.models.Revista
import com.example.practica1711.utils.RevistasUtils

class RevistasAdapter(context: Context, private val revistas: List<Revista>) :
    ArrayAdapter<Revista>(context, R.layout.item_revista, revistas) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_revista, parent, false)

        val revista = getItem(position)

        val imgPortadaRevista = view.findViewById<ImageView>(R.id.imgPortadaRevista)
        val txtTituloRevista = view.findViewById<TextView>(R.id.txtTituloRevista)
        val txtMesRevista = view.findViewById<TextView>(R.id.txtMesRevista)
        val txtAnioRevista = view.findViewById<TextView>(R.id.txtAnioRevista)
        val txtEnlaceRevista = view.findViewById<TextView>(R.id.txtEnlaceRevista)

        txtTituloRevista.text = revista?.titulo ?: "Revista Mensual UTEQ"

        val nombreMes = RevistasUtils.obtenerNombreMes(revista?.mes)
        txtMesRevista.text = if (revista?.anio != null) "$nombreMes ${revista.anio}" else nombreMes
        txtAnioRevista.text = if (revista?.anio != null) "Año: ${revista.anio}" else ""

        val url = revista?.url
        txtEnlaceRevista.text = if (!url.isNullOrBlank()) "Ver revista PDF" else "Sin PDF disponible"

        if (!revista?.imagen.isNullOrBlank()) {
            Glide.with(context)
                .load(revista?.imagen)
                .placeholder(R.drawable.bg_image_placeholder)
                .error(R.drawable.bg_image_placeholder)
                .into(imgPortadaRevista)
        } else {
            imgPortadaRevista.setImageResource(R.drawable.bg_image_placeholder)
        }

        val abrirListener = View.OnClickListener {
            abrirEnlace(url)
        }

        view.setOnClickListener(abrirListener)
        imgPortadaRevista.setOnClickListener(abrirListener)
        txtEnlaceRevista.setOnClickListener(abrirListener)

        return view
    }

    private fun abrirEnlace(url: String?) {
        if (url.isNullOrBlank()) {
            Toast.makeText(context, "Enlace PDF no disponible", Toast.LENGTH_SHORT).show()
            return
        }
        try {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            context.startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(context, "No se pudo abrir el documento PDF", Toast.LENGTH_SHORT).show()
        }
    }
}
