package com.example.practica1711

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.LinearLayout
import android.widget.ListView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.practica1711.adapters.RevistasAdapter
import com.example.practica1711.utils.RevistasUtils
import com.example.practica1711.utils.SupabaseErrorHandler
import com.facebook.shimmer.ShimmerFrameLayout
import io.github.jan.supabase.exceptions.RestException
import kotlinx.coroutines.launch

class RevistasActivity : AppCompatActivity() {

    private lateinit var listViewRevistas: ListView
    private lateinit var shimmerRevistas: ShimmerFrameLayout
    private lateinit var txtSinRevistas: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_revistas)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.mainRevistas)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        listViewRevistas = findViewById(R.id.listViewRevistas)
        shimmerRevistas = findViewById(R.id.shimmerRevistas)
        txtSinRevistas = findViewById(R.id.txtSinRevistas)

        configurarNavegacion()
        consultarRevistas()
    }

    private fun configurarNavegacion() {
        findViewById<LinearLayout>(R.id.btnTabNoticias).setOnClickListener {
            val intent = Intent(this, NoticiasActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_REORDER_TO_FRONT
            startActivity(intent)
        }

        findViewById<LinearLayout>(R.id.btnTabVideos).setOnClickListener {
            val intent = Intent(this, VideosYoutubeActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_REORDER_TO_FRONT
            startActivity(intent)
        }

        findViewById<LinearLayout>(R.id.btnTabMas).setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_REORDER_TO_FRONT
            startActivity(intent)
        }
    }

    private fun consultarRevistas() {
        shimmerRevistas.visibility = View.VISIBLE
        shimmerRevistas.startShimmer()
        listViewRevistas.visibility = View.GONE
        txtSinRevistas.visibility = View.GONE

        lifecycleScope.launch {
            try {
                val revistas = RevistasUtils.obtenerUltimasRevistas()

                if (revistas.isEmpty()) {
                    txtSinRevistas.visibility = View.VISIBLE
                } else {
                    val adapter = RevistasAdapter(this@RevistasActivity, revistas)
                    listViewRevistas.adapter = adapter
                    listViewRevistas.visibility = View.VISIBLE
                }
            } catch (e: RestException) {
                SupabaseErrorHandler.show(this@RevistasActivity, e)
            } catch (e: Exception) {
                SupabaseErrorHandler.show(this@RevistasActivity, e)
            } finally {
                shimmerRevistas.stopShimmer()
                shimmerRevistas.visibility = View.GONE
            }
        }
    }
}
