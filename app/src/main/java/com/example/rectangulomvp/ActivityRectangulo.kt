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
import com.example.rectangulomvp.Vistas.MainActivity
import com.example.rectangulomvp.R
import com.example.rectangulomvp.Contratos.ContratoRectangulo
import com.example.rectangulomvp.Presentadores.PresentadorRectangulo

class ActivityRectangulo : AppCompatActivity(), ContratoRectangulo.RectanguloView{

    private lateinit var txvRes: TextView

    private lateinit var presentador: ContratoRectangulo.RectanguloPresenter


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_rectangulo)

        //Inicializar los comentarios

        val txtl1=findViewById<EditText>(R.id.edtL1)
        val txtl2=findViewById<EditText>(R.id.edtL2)
        val btnArea=findViewById<Button>(R.id.btnArea)
        val btnPerimetro=findViewById<Button>(R.id.btnPerimetro)
        val btnTipo=findViewById<Button>(R.id.btnTipo)

        //Ocupamos un textview
        txvRes=findViewById<TextView>(R.id.txvResultado)

        presentador=PresentadorRectangulo(this)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //Se declara el apartado de las acciones a realizar el usuario
        //como al momento de darle click a un objeto

        btnPerimetro.setOnClickListener {
            val l1=txtl1.text.toString().toFloat()
            val l2=txtl2.text.toString().toFloat()
            presentador.calcularPerimetro(l1,l2)

        }
        btnArea.setOnClickListener {
            val l1=txtl1.text.toString().toFloat()
            val l2=txtl2.text.toString().toFloat()
            presentador.calcularArea(l1,l2)
        }
        btnTipo.setOnClickListener {
            val l1=txtl1.text.toString().toFloat()
            val l2=txtl2.text.toString().toFloat()
            presentador.calcularTipoRectangulo(l1,l2)
        }
    }

    fun previo(view: View) {
    val previo= Intent(this, MainActivity::class.java)
        startActivity(previo)
    }

    override fun showArea(area: Float) {
        txvRes.text="El area es: ${area}"
    }

    override fun showPerimetro(perimetro: Float) {
        txvRes.text="El perimetro es: ${perimetro}"
    }

    override fun showTipoRectangulo(tipo: String) {
        txvRes.text="El tipo de rectangulo es: ${tipo}"
    }

    override fun showError(msg: String) {
        txvRes.text=msg
    }
}