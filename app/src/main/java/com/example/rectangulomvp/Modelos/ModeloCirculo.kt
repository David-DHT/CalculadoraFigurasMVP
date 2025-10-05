package com.example.rectangulomvp.Modelos

import com.example.rectangulomvp.Contratos.ContratoCirculo

class ModeloCirculo: ContratoCirculo.CirculoModel {
    override fun areaCirculo(radio: Float): Float {

        val area= Math.PI.toFloat()*radio*radio
        return area
    }
    override fun perimetroCirculo(radio: Float): Float {

        val perimetro=Math.PI.toFloat()*(radio+radio)
        return perimetro
    }
    override fun validarCirculo(radio: Float): Boolean {
        if(radio>0)
            return true
        else
            return false
    }

}