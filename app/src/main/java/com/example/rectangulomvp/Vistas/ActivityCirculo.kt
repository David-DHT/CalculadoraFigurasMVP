package com.example.rectangulomvp.Vistas

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.rectangulomvp.Contratos.ContratoCirculo
import com.example.rectangulomvp.Contratos.ContratoTriangulo
import com.example.rectangulomvp.Presentadores.PresentadorCirculo
import com.example.rectangulomvp.Presentadores.TrianguloPresentador
import com.example.rectangulomvp.R


class ActivityCirculo : AppCompatActivity(), ContratoCirculo.CirculoView {

    private lateinit var txvRes: TextView

    private lateinit var presentador: ContratoCirculo.CirculoPresenter

    fun setPresentador(presentador: ContratoCirculo.CirculoPresenter)
    {
        this.presentador=presentador
    }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_circulo)

        val txtRadio=findViewById<EditText>(R.id.edtRadio)
        val btnArea=findViewById<Button>(R.id.btnAreaCirculo)
        val btnPerimetro=findViewById<Button>(R.id.btnPerimetroCirculo)

        txvRes=findViewById<TextView>(R.id.txvResultadoPentagono)

        presentador= PresentadorCirculo(this)


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        btnArea.setOnClickListener {
            val radio=txtRadio.text.toString().toFloat()
            presentador.areaCirculo(radio)
        }

        btnPerimetro.setOnClickListener {
            val radio=txtRadio.text.toString().toFloat()
            presentador.perimetroCirculo(radio)
        }
    }
    fun Principal(view: View)
    {
        val principal= Intent(this, MainActivity::class.java)
        startActivity(principal)
    }
    override fun showArea(area: Float) {
        txvRes.text="El area es: ${area}"
    }
    override fun showPerimetro(perimetro: Float) {
        txvRes.text="El perimetro es: ${perimetro}"
    }
    override fun showError(msg: String) {
        txvRes.text=msg
    }
}