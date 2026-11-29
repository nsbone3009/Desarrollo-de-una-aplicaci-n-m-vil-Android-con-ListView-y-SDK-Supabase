package com.example.practica1711.utils

import com.example.practica1711.data.SupabaseManager
import com.example.practica1711.models.VideoYoutube
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Order

object VideosYoutubeUtils {
    suspend fun obtenerUltimosVideos(): List<VideoYoutube> {
        return SupabaseManager.client.from("videos_youtube")
            .select {
                order("fecha_publicacion", Order.DESCENDING)
                limit(10)
            }
            .decodeList<VideoYoutube>()
    }
}
