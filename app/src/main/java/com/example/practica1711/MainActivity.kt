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
        actvmaterias = findViewById(R.id.actvmaterias)
        lvAlumnos = findViewById(R.id.lvAlumnos)
        shimmerFrameLayout = findViewById(R.id.shimmerFrameLayout)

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

    private fun consultarMaterias(nivelId: Int) {
        lifecycleScope.launch {
            try {
                val materias = SupabaseManager.client
                    .from("materias")
                    .select {
                        filter {
                            eq("nivel", nivelId)
                        }
                        order("nombre", Order.ASCENDING)
                    }
                    .decodeList<Materia>()

                val nombresMaterias = materias.map { it.nombre ?: "" }
                val adapterMaterias = ArrayAdapter(
                    this@MainActivity,
                    android.R.layout.simple_dropdown_item_1line,
                    nombresMaterias
                )
                actvmaterias.setAdapter(adapterMaterias)

                actvmaterias.setOnItemClickListener { parentMateria, _, posMateria, _ ->
                    val materiaSeleccionada = parentMateria.getItemAtPosition(posMateria).toString()
                    Toast.makeText(this@MainActivity, "Materia: $materiaSeleccionada", Toast.LENGTH_SHORT).show()
                }
            } catch (e: RestException) {
                SupabaseErrorHandler.show(this@MainActivity, e)
            } catch (e: Exception) {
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

                val adapter = AlumnoAdapter(this@MainActivity, alumnos)
                lvAlumnos.adapter = adapter

                lvAlumnos.setOnItemClickListener { parent, _, position, _ ->
                    val item = parent.getItemAtPosition(position)
                    if (item is Alumno) {
                        Toast.makeText(this@MainActivity, "Alumno: ${item.nombres}", Toast.LENGTH_SHORT).show()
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
