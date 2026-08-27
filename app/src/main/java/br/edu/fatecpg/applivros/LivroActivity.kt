package br.edu.fatecpg.applivros

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.floatingactionbutton.FloatingActionButton

class LivroActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_livro)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val livro = findViewById<TextView>(R.id.txv_desc_livro)
        val autor = findViewById<TextView>(R.id.txv_desc_autor)
        val fabVolta = findViewById<FloatingActionButton>(R.id.fab_Voltar)
        val descricaoL = intent.getStringExtra("nome_livro")
        val descricaoA = intent.getStringExtra("nome_autor")

        livro.text = "Livro: $descricaoL"
        autor.text = "Autor: $descricaoA"
        fabVolta.setOnClickListener {
            finish()
        }
    }
}