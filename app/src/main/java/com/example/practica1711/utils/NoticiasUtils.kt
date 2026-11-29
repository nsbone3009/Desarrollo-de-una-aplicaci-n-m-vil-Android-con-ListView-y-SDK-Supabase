package com.example.practica1711.utils

import com.example.practica1711.data.SupabaseManager
import com.example.practica1711.models.Noticia
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Order

object NoticiasUtils {
    suspend fun obtenerUltimasNoticias(): List<Noticia> {
        return SupabaseManager.client.from("noticias")
            .select {
                order("fecha_publicacion", Order.DESCENDING)
                limit(10)
            }
            .decodeList<Noticia>()
    }
}
