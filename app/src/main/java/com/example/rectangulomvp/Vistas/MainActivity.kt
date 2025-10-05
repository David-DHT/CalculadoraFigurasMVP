package com.example.rectangulomvp.Vistas

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.view.View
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

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    fun siguiente(view:View){
        val sig= Intent(this, ActivityRectangulo::class.java)
    startActivity(sig)
    }
    fun triangulo(view:View){
        val sig= Intent(this, Activity_triangulo::class.java)
        startActivity(sig)

    }
    fun pentagono(view:View){
        val sig= Intent(this, ActivityPentagono::class.java)
        startActivity(sig)
    }
    fun circulo(view:View){
        val sig = Intent(this, ActivityCirculo::class.java)
        startActivity(sig)
    }

}