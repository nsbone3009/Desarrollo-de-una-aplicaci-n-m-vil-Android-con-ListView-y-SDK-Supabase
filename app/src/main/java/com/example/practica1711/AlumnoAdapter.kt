package com.example.practica1711

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.TextView
import coil.load
import com.example.practica1711.models.Alumno

class AlumnoAdapter(context: Context, private val alumnos: List<Alumno>) :
    ArrayAdapter<Alumno>(context, R.layout.item_alumno, alumnos) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_alumno, parent, false)

        val alumno = getItem(position)

        val imgFoto = view.findViewById<ImageView>(R.id.imgFoto)
        val txtNombre = view.findViewById<TextView>(R.id.txtNombre)
        val txtCorreo = view.findViewById<TextView>(R.id.txtCorreo)
        val txtTelefono = view.findViewById<TextView>(R.id.txtTelefono)

        txtNombre.text = alumno?.nombres ?: ""
        txtCorreo.text = alumno?.correo ?: "Sin correo"
        txtTelefono.text = alumno?.telefono ?: "Sin teléfono"

        // Aplicar fondos alternados entre verde suave y blanco en la tarjeta interna
        val cardAlumno = view.findViewById<View>(R.id.cardAlumno) ?: view
        if (position % 2 == 0) {
            cardAlumno.setBackgroundResource(R.drawable.bg_item_alumno_green)
        } else {
            cardAlumno.setBackgroundResource(R.drawable.bg_item_alumno_white)
        }

        if (!alumno?.foto.isNullOrBlank()) {
            imgFoto.load(alumno?.foto) {
                crossfade(true)
                placeholder(R.mipmap.ic_launcher_round)
                error(R.mipmap.ic_launcher_round)
            }
        } else {
            imgFoto.setImageResource(R.mipmap.ic_launcher_round)
        }

        return view
    }
}
