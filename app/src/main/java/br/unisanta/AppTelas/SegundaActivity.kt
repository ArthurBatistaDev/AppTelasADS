package br.unisanta.AppTelas

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.floatingactionbutton.FloatingActionButton

class SegundaActivity : AppCompatActivity(R.layout.activity_segunda) {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val txtNome = findViewById<TextView>(R.id.txt_Nome)
        val txtAutor = findViewById<TextView>(R.id.txt_Autor)
        val txtAno = findViewById<TextView>(R.id.txt_Ano)
        txtNome.text = intent.getStringExtra("NomeLivro")
        txtAutor.text = intent.getStringExtra("AutorLivro")
        txtAno.text = intent.getStringExtra("AnoLivro")



        val fabVolta = findViewById<FloatingActionButton>(R.id.fab_volta)
        fabVolta.setOnClickListener{
            finish()
        }

    }
}