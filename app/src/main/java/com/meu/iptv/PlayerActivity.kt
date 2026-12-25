package com.meu.iptv

import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView

class PlayerActivity : AppCompatActivity() {
    private lateinit var player: ExoPlayer

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val nome = intent.getStringExtra("nome") ?: ""
        val url = intent.getStringExtra("url") ?: ""

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(android.graphics.Color.BLACK)
        }
        val titulo = TextView(this).apply {
            text = nome
            textSize = 20f
            setTextColor(android.graphics.Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(0, 20, 0, 20)
        }
        val pv = PlayerView(this).apply {
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f
            )
        }
        val btnCast = Button(this).apply { text = "📺 Transmitir para TV" }

        root.addView(titulo)
        root.addView(pv)
        root.addView(btnCast)
        setContentView(root)

        player = ExoPlayer.Builder(this).build()
        pv.player = player
        player.setMediaItem(MediaItem.fromUri(url))
        player.prepare()
        player.playWhenReady = true

        btnCast.setOnClickListener {
            // Por enquanto só avisa. O Cast real vem depois.
            android.widget.Toast.makeText(this, "Use o ícone de Cast do Android ou espelhamento de tela", android.widget.Toast.LENGTH_LONG).show()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        player.release()
    }
}
