package com.example.rectangulomvp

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
import com.example.rectangulomvp.Contratos.ContratoPentagono
import com.example.rectangulomvp.Presentadores.PresentadorPentagono
import com.example.rectangulomvp.Vistas.MainActivity

class ActivityPentagono : AppCompatActivity(), ContratoPentagono.PentagonoView {


    private lateinit var txvRes: TextView

    private lateinit var presentador: ContratoPentagono.PentagonoPresenter

    fun setPresentador(presentador: ContratoPentagono.PentagonoPresenter) {
        this.presentador=presentador
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_pentagono)

        val txtLados=findViewById<EditText>(R.id.edtLPentagono)
        val txtApotema=findViewById<EditText>(R.id.edtApotema)
        val btnArea=findViewById<Button>(R.id.btnAreaPentagono)
        val btnPerimetro=findViewById<Button>(R.id.btnPerimetroPentagono)

        txvRes=findViewById<TextView>(R.id.txvResultadoPentagono)
        presentador= PresentadorPentagono(this)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->

            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        btnPerimetro.setOnClickListener {

            val lado=txtLados.text.toString().toFloat()
            presentador.perimetroPentagono(lado)

        }
        btnArea.setOnClickListener {

            val lado=txtLados.text.toString().toFloat()
            val apotema=txtApotema.text.toString().toFloat()
            presentador.areaPentagono(lado,apotema)
        }
    }
    fun principal(view: View){
        val principal = Intent(this, MainActivity::class.java)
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