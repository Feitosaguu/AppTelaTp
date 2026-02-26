package com.example.apptelas

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.floatingactionbutton.FloatingActionButton
import org.w3c.dom.Text

class SegundaActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_segunda)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val txtNome = findViewById<TextView>(R.id.txt_nomelivro)
        val txtAutor = findViewById<TextView>(R.id.txt_autorlivro)
        val txtAno = findViewById<TextView>(R.id.txt_anolivro)
        txtNome.text = intent.getStringExtra("NomeLivro")
        txtAutor.text = intent.getStringExtra("AutorLivro")
        txtAno.text = intent.getStringExtra("AnoLivro")

        val favVolta = findViewById<FloatingActionButton>(R.id.fab_volta)
        favVolta.setOnClickListener{
            finish()
        }
    }
}