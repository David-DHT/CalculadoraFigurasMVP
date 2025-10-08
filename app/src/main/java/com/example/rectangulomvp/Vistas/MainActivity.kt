package com.example.rectangulomvp.Vistas

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Spinner
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.rectangulomvp.ActivityPentagono
import com.example.rectangulomvp.ActivityRectangulo
import com.example.rectangulomvp.Activity_triangulo
import com.example.rectangulomvp.R

class MainActivity : AppCompatActivity() {


    /*Este activity es el menu principal en donde a traves de diferentes activitys nos
    conectaran a distintos formularios, cada uno a una figura distinta para calcular las
    diferentes operaciones de las figuras como su area y perimetro

    DAVID HERNANDEZ TORRES 4B
    */

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)


        val spinner=findViewById<Spinner>(R.id.spnopcion)
        val boton= findViewById<Button>(R.id.btnIr)

        val opciones= arrayOf("Triangulo","Rectangulo","Circulo","Pentagono")
        val adaptador= ArrayAdapter<String>(this,androidx.appcompat.R.layout.support_simple_spinner_dropdown_item,opciones)

        spinner.adapter=adaptador

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        boton.setOnClickListener {
            when(spinner.selectedItem.toString())
            {
                "Triangulo"->{
                    val sig= Intent(this, Activity_triangulo::class.java)
                    startActivity(sig)
                }
                "Rectangulo"->{
                    val sig= Intent(this, ActivityRectangulo::class.java)
                    startActivity(sig)
                }
                "Circulo"->{
                    val sig = Intent(this, ActivityCirculo::class.java)
                    startActivity(sig)
                }
                "Pentagono"->{
                    val sig= Intent(this, ActivityPentagono::class.java)
                    startActivity(sig)
                }
            }

        }
    }

}