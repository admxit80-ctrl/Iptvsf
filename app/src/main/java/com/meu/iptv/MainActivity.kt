package com.meu.iptv

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val rv = RecyclerView(this)
        rv.layoutManager = LinearLayoutManager(this)
        rv.adapter = CanalAdapter(Canais.lista) { canal ->
            val i = Intent(this, PlayerActivity::class.java)
            i.putExtra("nome", canal.nome)
            i.putExtra("url", canal.url)
            startActivity(i)
        }
        setContentView(rv)
    }
}
