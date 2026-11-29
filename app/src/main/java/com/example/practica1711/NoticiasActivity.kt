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
import com.example.practica1711.adapters.NoticiasAdapter
import com.example.practica1711.utils.NoticiasUtils
import com.example.practica1711.utils.SupabaseErrorHandler
import com.facebook.shimmer.ShimmerFrameLayout
import io.github.jan.supabase.exceptions.RestException
import kotlinx.coroutines.launch

class NoticiasActivity : AppCompatActivity() {

    private lateinit var listViewNoticias: ListView
    private lateinit var shimmerNoticias: ShimmerFrameLayout
    private lateinit var txtSinNoticias: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_noticias)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.mainNoticias)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        listViewNoticias = findViewById(R.id.listViewNoticias)
        shimmerNoticias = findViewById(R.id.shimmerNoticias)
        txtSinNoticias = findViewById(R.id.txtSinNoticias)

        configurarNavegacion()
        consultarNoticias()
    }

    private fun configurarNavegacion() {
        findViewById<LinearLayout>(R.id.btnTabVideos).setOnClickListener {
            val intent = Intent(this, VideosYoutubeActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_REORDER_TO_FRONT
            startActivity(intent)
        }

        findViewById<LinearLayout>(R.id.btnTabRevistas).setOnClickListener {
            val intent = Intent(this, RevistasActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_REORDER_TO_FRONT
            startActivity(intent)
        }

        findViewById<LinearLayout>(R.id.btnTabMas).setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_REORDER_TO_FRONT
            startActivity(intent)
        }
    }

    private fun consultarNoticias() {
        shimmerNoticias.visibility = View.VISIBLE
        shimmerNoticias.startShimmer()
        listViewNoticias.visibility = View.GONE
        txtSinNoticias.visibility = View.GONE

        lifecycleScope.launch {
            try {
                val noticias = NoticiasUtils.obtenerUltimasNoticias()

                if (noticias.isEmpty()) {
                    txtSinNoticias.visibility = View.VISIBLE
                } else {
                    val adapter = NoticiasAdapter(this@NoticiasActivity, noticias)
                    listViewNoticias.adapter = adapter
                    listViewNoticias.visibility = View.VISIBLE
                }
            } catch (e: RestException) {
                SupabaseErrorHandler.show(this@NoticiasActivity, e)
            } catch (e: Exception) {
                SupabaseErrorHandler.show(this@NoticiasActivity, e)
            } finally {
                shimmerNoticias.stopShimmer()
                shimmerNoticias.visibility = View.GONE
            }
        }
    }
}
