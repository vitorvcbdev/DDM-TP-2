package br.vitorvcbdev.cadastroaluno.View

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import br.vitorvcbdev.cadastroaluno.Model.Aluno
import com.example.ddmtp2.AlunoActivity
import com.example.ddmtp2.R
import com.google.android.material.floatingactionbutton.FloatingActionButton
import kotlin.random.Random

class MainActivity : AppCompatActivity(R.layout.activity_main) {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->

            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        val edtNome = findViewById<EditText>(R.id.edt_nome)
        val btnCadastrar = findViewById<Button>(R.id.btnCadastrar)
        val fabAvanca = findViewById<FloatingActionButton>(R.id.fabAvanca)

        var alunodados = Aluno("O aluno não foi cadastrado","Falta do RA")

        btnCadastrar.setOnClickListener {
            val nome = edtNome.text.toString()
            val RA = gerarRA()

            alunodados = Aluno(nome,RA)

            alertaSucesso()
            edtNome.text.clear()
        }

        fabAvanca.setOnClickListener {
            val intent = Intent(this, AlunoActivity::class.java)
            intent.putExtra("nomeAluno", alunodados.nomeAluno)
            intent.putExtra("RAaluno", alunodados.RA)
            startActivity(intent)
        }

    }

    fun gerarRA(): String{
        val RA = Random.nextInt(10000,99999)
        return RA.toString()
    }

    fun alertaSucesso(){
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Sucesso")
        builder.setMessage("O aluno foi cadastrado")
        val alert = builder.create()
        alert.show()
    }
}