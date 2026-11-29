package com.example.practica1711.models

import kotlinx.serialization.Serializable

@Serializable
data class Noticia(
    val id: Long? = null,
    val titulo: String? = null,
    val categoria: String? = null,
    val fecha_publicacion: String? = null,
    val url: String? = null,
    val imagen: String? = null
)
