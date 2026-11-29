package com.example.practica1711

import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import android.widget.ListView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.practica1711.data.SupabaseManager
import com.example.practica1711.models.Alumno
import com.example.practica1711.models.Materia
import com.example.practica1711.utils.SupabaseErrorHandler
import com.facebook.shimmer.ShimmerFrameLayout
import com.google.android.material.textfield.MaterialAutoCompleteTextView
import io.github.jan.supabase.exceptions.RestException
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Order
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    private lateinit var listaNiveles: AutoCompleteTextView
    private lateinit var actvmaterias: AutoCompleteTextView
    private lateinit var lvAlumnos: ListView
    private lateinit var shimmerFrameLayout: ShimmerFrameLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        listaNiveles = findViewById(R.id.listaNiveles)
        actvmaterias = findViewById(R.id.listaMaterias)
        lvAlumnos = findViewById(R.id.lvAlumnos)
        shimmerFrameLayout = findViewById(R.id.shimmerFrameLayout)

        // Paso 11 / 13.1: Agregar encabezado opcional al ListView antes de cargar adaptador
        val headerView = layoutInflater.inflate(R.layout.ly_header, null, false)
        if (lvAlumnos.headerViewsCount == 0) {
            lvAlumnos.addHeaderView(headerView)
        }

        // Permitir regresar a Noticias desde el logo en el encabezado
        findViewById<View>(R.id.imageView)?.setOnClickListener {
            val intent = android.content.Intent(this, NoticiasActivity::class.java)
            intent.flags = android.content.Intent.FLAG_ACTIVITY_REORDER_TO_FRONT
            startActivity(intent)
        }

        configurarDropdownNiveles()
        consultarAlumnos()
    }

    private fun configurarDropdownNiveles() {
        val adapterNiveles = ArrayAdapter.createFromResource(
            this,
            R.array.niveles,
            android.R.layout.simple_dropdown_item_1line
        )
        listaNiveles.setAdapter(adapterNiveles)

        listaNiveles.setOnItemClickListener { parent, _, position, _ ->
            val nivelSeleccionado = parent.getItemAtPosition(position).toString()
            Toast.makeText(this, "Seleccionado: $nivelSeleccionado", Toast.LENGTH_SHORT).show()

            // Limpiar materias anteriores al cambiar de semestre
            actvmaterias.setText("")
            actvmaterias.setAdapter(null)

            consultarMaterias(position + 1)
        }
    }

    private fun consultarMaterias(nivel: Int) {
        lifecycleScope.launch {
            val selector = findViewById<MaterialAutoCompleteTextView>(R.id.listaMaterias)
            selector.setText("")
            selector.setSimpleItems(emptyArray<String>())
            try {
                val materias = SupabaseManager.client.from("materias")
                    .select {
                        filter { eq("nivel", nivel) }
                        order("nombre", Order.ASCENDING)
                    }
                    .decodeList<Materia>()
                selector.setSimpleItems(
                    materias.map { it.nombre.orEmpty() }.toTypedArray()
                )
            } catch (e: RestException) {
                SupabaseErrorHandler.show(this@MainActivity, e)
            }
        }
    }

    private fun consultarAlumnos() {
        shimmerFrameLayout.visibility = View.VISIBLE
        shimmerFrameLayout.startShimmer()
        lvAlumnos.visibility = View.GONE

        lifecycleScope.launch {
            try {
                val alumnos = SupabaseManager.client
                    .from("alumnos")
                    .select {
                        order("nombres", Order.ASCENDING)
                    }
                    .decodeList<Alumno>()

                // Cargar alumnos utilizando AlumnoAdapter (adaptador personalizado)
                val adapter = AlumnoAdapter(this@MainActivity, alumnos)
                lvAlumnos.adapter = adapter

                // Evento de selección al hacer clic en un alumno
                lvAlumnos.setOnItemClickListener { parent, _, position, _ ->
                    val item = parent.getItemAtPosition(position)
                    when (item) {
                        is Alumno -> {
                            Toast.makeText(this@MainActivity, "Alumno: ${item.nombres}", Toast.LENGTH_SHORT).show()
                        }
                        is Map<*, *> -> {
                            val nombre = item["nombres"]?.toString() ?: ""
                            Toast.makeText(this@MainActivity, "Alumno: $nombre", Toast.LENGTH_SHORT).show()
                        }
                    }
                }
            } catch (e: RestException) {
                SupabaseErrorHandler.show(this@MainActivity, e)
            } catch (e: Exception) {
                SupabaseErrorHandler.show(this@MainActivity, e)
            } finally {
                shimmerFrameLayout.stopShimmer()
                shimmerFrameLayout.visibility = View.GONE
                lvAlumnos.visibility = View.VISIBLE
            }
        }
    }
}

