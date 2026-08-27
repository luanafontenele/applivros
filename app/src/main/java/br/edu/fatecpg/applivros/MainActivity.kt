package br.edu.fatecpg.applivros

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val nomeLivro = findViewById<EditText>(R.id.edt_livro)
        val nomeAutor = findViewById<EditText>(R.id.edt_autor)
        val btnSalvar = findViewById<Button>(R.id.btn_cadastrar)
        val fabAvanca = findViewById<FloatingActionButton>(R.id.floating_avancar)


        btnSalvar.setOnClickListener {
            Toast.makeText(this,"Salvar Com Sucesso!",Toast.LENGTH_SHORT).show()
        }
        fabAvanca.setOnClickListener(){
            val intent = Intent(this, LivroActivity::class.java)
            intent.putExtra("nome_livro", nomeLivro.text.toString())
            intent.putExtra("nome_autor", nomeAutor.text.toString())
            startActivity(intent)
        }
    }
}