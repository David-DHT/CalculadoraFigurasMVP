package com.example.rectangulomvp.Modelos

import com.example.rectangulomvp.Contratos.ContratoPentagono

class ModeloPentagono: ContratoPentagono.PentagonoModel {
    override fun areaPentagono(lado: Float, apotema: Float): Float {

        val area=(5*lado*apotema)/2
        return area
    }

    override fun perimetroPentagono(lado: Float): Float {
        val perimetro=lado*5
        return perimetro
    }

    override fun validarPentagono(value: Float): Boolean {
        if(value>0)
            return true
        else
            return false
    }
}