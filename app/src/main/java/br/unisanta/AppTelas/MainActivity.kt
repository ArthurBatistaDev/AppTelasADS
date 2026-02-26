package br.unisanta.AppTelas

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.setPadding
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity(R.layout.activity_main) {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val edtNome = findViewById<EditText>(R.id.edt_Nome)
        val edtAutor = findViewById<EditText>(R.id.edt_Autor)
        val edtAno = findViewById<EditText>(R.id.edt_Ano)
        val btnCad = findViewById<Button>(R.id.btn_Cadastrar)
        var nome=""
        var autor=""
        var ano=""
        btnCad.setOnClickListener {
            nome = edtNome.text.toString()
            autor = edtAutor.text.toString()
            ano = edtAno.text.toString()

        }

        val fabAvanca = findViewById<FloatingActionButton>(R.id.fab_avanca)
        fabAvanca.setOnClickListener{
            val intent = Intent(this, SegundaActivity::class.java)

            intent.putExtra("NomeLivro", nome)
            intent.putExtra("AutorLivro", autor)
            intent.putExtra("AnoLivro", ano)

            startActivity(intent)
        }
    }
}