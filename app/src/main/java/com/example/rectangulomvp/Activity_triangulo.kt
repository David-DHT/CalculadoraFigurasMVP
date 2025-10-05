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
import com.example.rectangulomvp.Contratos.ContratoTriangulo
import com.example.rectangulomvp.Presentadores.TrianguloPresentador

class Activity_triangulo : AppCompatActivity(),ContratoTriangulo.Vista {

    private lateinit var txvRes: TextView
    private lateinit var presentador: ContratoTriangulo.Presentador

    fun setPresentador(presentador: ContratoTriangulo.Presentador)
    {
        this.presentador=presentador
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_triangulo)

        val txtL1=findViewById<EditText>(R.id.edtL1Triangulo)
        val txtL2=findViewById<EditText>(R.id.edtL2Triangulo)
        val txtL3=findViewById<EditText>(R.id.edtL3Triangulo)
        val btnArea=findViewById<Button>(R.id.btnAreaTriangulo)
        val btnPerimetro=findViewById<Button>(R.id.btnPerimetroTriangulo)
        val btnTipo=findViewById<Button>(R.id.btnTipoTriangulo)
        txvRes=findViewById<TextView>(R.id.txvResultadoTriangulo)

        presentador= TrianguloPresentador(this)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        btnPerimetro.setOnClickListener{
            val l1=txtL1.text.toString().toFloat()
            val l2=txtL2.text.toString().toFloat()
            val l3=txtL3.text.toString().toFloat()
            presentador.perimetro(l1,l2,l3)
            //val perimetro=l1+l2+l3
            //    txtResultado.text="El perimetro es :${perimetro}"

        }
        btnArea.setOnClickListener{
            val l1=txtL1.text.toString().toFloat()
            val l2=txtL2.text.toString().toFloat()
            val l3=txtL3.text.toString().toFloat()
            presentador.area(l1,l2,l3)
            //val s=(l1+l2+l3)/2

            //val area=Math.sqrt((s*(s-l1)*(s-l2)*(s-l3)).toDouble())
            //  txtResultado.text="El area es :${area}"
        }
        btnTipo.setOnClickListener{

            val l1=txtL1.text.toString().toFloat()
            val l2=txtL2.text.toString().toFloat()
            val l3=txtL3.text.toString().toFloat()

            presentador.tipo(l1,l2,l3)
            /*  var tipo=""
              if(l1==l2 && l2==l3){

                  tipo="El triangulo es equilatero"
              }else if(l1!=l2 && l2!=l3 && l1!=l3){
                  tipo="El triangulo es escaleno"
              }
              else{
                  tipo="El triangulo es isoceles"
              }
             */
        }
    }
    fun principal (view: View){
        val principal = Intent(this, MainActivity::class.java)
        startActivity(principal)
    }
    override fun showArea(a: Float) {
        txvRes.text="El area es :${a}"
    }
    override fun showPerimetro(p: Float) {
        txvRes.text="El perimetro es :${p}"
    }
    override fun showTipo(t: String) {
        txvRes.text="El triangulo es :${t}"
    }
    override fun showError(msg: String) {
        txvRes.text=msg
    }
}