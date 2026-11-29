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
import com.example.practica1711.models.Noticia

class NoticiasAdapter(context: Context, private val noticias: List<Noticia>) :
    ArrayAdapter<Noticia>(context, R.layout.item_noticia, noticias) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_noticia, parent, false)

        val noticia = getItem(position)

        val txtCategoriaNoticia = view.findViewById<TextView>(R.id.txtCategoriaNoticia)
        val txtTituloNoticia = view.findViewById<TextView>(R.id.txtTituloNoticia)
        val imgPortadaNoticia = view.findViewById<ImageView>(R.id.imgPortadaNoticia)
        val txtFechaNoticia = view.findViewById<TextView>(R.id.txtFechaNoticia)
        val txtEnlaceNoticia = view.findViewById<TextView>(R.id.txtEnlaceNoticia)

        txtCategoriaNoticia.text = noticia?.categoria ?: "Institucional"
        txtTituloNoticia.text = noticia?.titulo ?: "Sin título"
        txtFechaNoticia.text = noticia?.fecha_publicacion ?: "Sin fecha"

        val url = noticia?.url
        txtEnlaceNoticia.text = if (!url.isNullOrBlank()) "Leer noticia completa\n$url" else "Sin enlace disponible"

        if (!noticia?.imagen.isNullOrBlank()) {
            Glide.with(context)
                .load(noticia?.imagen)
                .placeholder(R.drawable.bg_image_placeholder)
                .error(R.drawable.bg_image_placeholder)
                .into(imgPortadaNoticia)
        } else {
            imgPortadaNoticia.setImageResource(R.drawable.bg_image_placeholder)
        }

        val abrirListener = View.OnClickListener {
            abrirEnlace(url)
        }

        view.setOnClickListener(abrirListener)
        txtEnlaceNoticia.setOnClickListener(abrirListener)

        return view
    }

    private fun abrirEnlace(url: String?) {
        if (url.isNullOrBlank()) {
            Toast.makeText(context, "Enlace no disponible", Toast.LENGTH_SHORT).show()
            return
        }
        try {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            context.startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(context, "No se pudo abrir el enlace", Toast.LENGTH_SHORT).show()
        }
    }
}
