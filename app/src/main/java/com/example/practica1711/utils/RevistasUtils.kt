package com.example.practica1711.utils

import com.example.practica1711.data.SupabaseManager
import com.example.practica1711.models.Revista
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Order

object RevistasUtils {
    suspend fun obtenerUltimasRevistas(): List<Revista> {
        return SupabaseManager.client.from("revistas")
            .select {
                order("anio", Order.DESCENDING)
                order("mes", Order.DESCENDING)
                limit(10)
            }
            .decodeList<Revista>()
    }

    fun obtenerNombreMes(mes: Int?): String {
        return when (mes) {
            1 -> "Enero"
            2 -> "Febrero"
            3 -> "Marzo"
            4 -> "Abril"
            5 -> "Mayo"
            6 -> "Junio"
            7 -> "Julio"
            8 -> "Agosto"
            9 -> "Septiembre"
            10 -> "Octubre"
            11 -> "Noviembre"
            12 -> "Diciembre"
            else -> "Mes desconocido"
        }
    }
}
