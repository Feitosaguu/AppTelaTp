package com.example.apptelas

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.floatingactionbutton.FloatingActionButton
import android.content.Intent
import android.widget.Button
import android.widget.EditText

class MainActivity : AppCompatActivity(R.layout.activity_main) {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val fabAvanca = findViewById<FloatingActionButton>(R.id.fab_avanca)
        val edtnome = findViewById<EditText>(R.id.edt_nomelivro)
        val edtautor = findViewById<EditText>(R.id.edt_autorlivro)
        val edtano = findViewById<EditText>(R.id.edt_anolivro)
        var nome = ""
        var autor = ""
        var ano =  ""
        val btnCadastrar = findViewById<Button>(R.id.button)
        btnCadastrar.setOnClickListener {
            nome = edtnome.text.toString()
            autor = edtautor.text.toString()
            ano = edtano.text.toString()

        }
        fabAvanca.setOnClickListener {
            val intent = Intent(this, SegundaActivity::class.java)
            intent.putExtra("NomeLivro",nome)
            intent.putExtra("AutorLivro", autor)
            intent.putExtra("AnoLivro", ano)
            startActivity(intent)
        }
    }
}