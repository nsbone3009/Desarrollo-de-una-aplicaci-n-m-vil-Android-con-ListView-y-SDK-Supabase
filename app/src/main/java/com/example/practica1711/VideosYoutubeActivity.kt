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
import com.example.practica1711.adapters.VideosYoutubeAdapter
import com.example.practica1711.utils.SupabaseErrorHandler
import com.example.practica1711.utils.VideosYoutubeUtils
import com.facebook.shimmer.ShimmerFrameLayout
import io.github.jan.supabase.exceptions.RestException
import kotlinx.coroutines.launch

class VideosYoutubeActivity : AppCompatActivity() {

    private lateinit var listViewVideosYoutube: ListView
    private lateinit var shimmerVideosYoutube: ShimmerFrameLayout
    private lateinit var txtSinVideosYoutube: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_videos_youtube)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.mainVideos)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        listViewVideosYoutube = findViewById(R.id.listViewVideosYoutube)
        shimmerVideosYoutube = findViewById(R.id.shimmerVideosYoutube)
        txtSinVideosYoutube = findViewById(R.id.txtSinVideosYoutube)

        configurarNavegacion()
        consultarVideos()
    }

    private fun configurarNavegacion() {
        findViewById<LinearLayout>(R.id.btnTabNoticias).setOnClickListener {
            val intent = Intent(this, NoticiasActivity::class.java)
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

    private fun consultarVideos() {
        shimmerVideosYoutube.visibility = View.VISIBLE
        shimmerVideosYoutube.startShimmer()
        listViewVideosYoutube.visibility = View.GONE
        txtSinVideosYoutube.visibility = View.GONE

        lifecycleScope.launch {
            try {
                val videos = VideosYoutubeUtils.obtenerUltimosVideos()

                if (videos.isEmpty()) {
                    txtSinVideosYoutube.visibility = View.VISIBLE
                } else {
                    val adapter = VideosYoutubeAdapter(this@VideosYoutubeActivity, videos)
                    listViewVideosYoutube.adapter = adapter
                    listViewVideosYoutube.visibility = View.VISIBLE
                }
            } catch (e: RestException) {
                SupabaseErrorHandler.show(this@VideosYoutubeActivity, e)
            } catch (e: Exception) {
                SupabaseErrorHandler.show(this@VideosYoutubeActivity, e)
            } finally {
                shimmerVideosYoutube.stopShimmer()
                shimmerVideosYoutube.visibility = View.GONE
            }
        }
    }
}
