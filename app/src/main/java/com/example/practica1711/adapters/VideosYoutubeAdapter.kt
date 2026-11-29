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
import com.example.practica1711.models.VideoYoutube

class VideosYoutubeAdapter(context: Context, private val videos: List<VideoYoutube>) :
    ArrayAdapter<VideoYoutube>(context, R.layout.item_video_youtube, videos) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_video_youtube, parent, false)

        val video = getItem(position)

        val txtTituloVideoYoutube = view.findViewById<TextView>(R.id.txtTituloVideoYoutube)
        val imgPortadaVideoYoutube = view.findViewById<ImageView>(R.id.imgPortadaVideoYoutube)
        val txtFechaVideoYoutube = view.findViewById<TextView>(R.id.txtFechaVideoYoutube)
        val txtEnlaceVideoYoutube = view.findViewById<TextView>(R.id.txtEnlaceVideoYoutube)

        txtTituloVideoYoutube.text = video?.titulo ?: "Sin título"
        txtFechaVideoYoutube.text = video?.fecha_publicacion ?: "Sin fecha"

        val url = video?.url
        txtEnlaceVideoYoutube.text = if (!url.isNullOrBlank()) "Reproducir video en YouTube\n$url" else "Sin enlace disponible"

        if (!video?.imagen.isNullOrBlank()) {
            Glide.with(context)
                .load(video?.imagen)
                .placeholder(R.drawable.bg_image_placeholder)
                .error(R.drawable.bg_image_placeholder)
                .into(imgPortadaVideoYoutube)
        } else {
            imgPortadaVideoYoutube.setImageResource(R.drawable.bg_image_placeholder)
        }

        val abrirListener = View.OnClickListener {
            abrirEnlace(url)
        }

        view.setOnClickListener(abrirListener)
        imgPortadaVideoYoutube.setOnClickListener(abrirListener)
        txtEnlaceVideoYoutube.setOnClickListener(abrirListener)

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
            Toast.makeText(context, "No se pudo abrir el video", Toast.LENGTH_SHORT).show()
        }
    }
}
