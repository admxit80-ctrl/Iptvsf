package com.meu.iptv

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.gms.cast.framework.CastButtonFactory
import com.google.android.gms.cast.framework.CastContext
import com.google.android.gms.cast.framework.CastSession
import com.google.android.gms.cast.framework.SessionManagerListener

class CastActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        CastContext.getSharedInstance(this)
        val tv = TextView(this).apply {
            text = "Use o ícone de Cast (📺) no canto da tela para escolher a TV.\n\nSe sua TV não aparecer, use espelhamento de tela (SmartView / LG TV Plus)."
            textSize = 18f
            setPadding(40, 40, 40, 40)
        }
        setContentView(tv)
    }
}
