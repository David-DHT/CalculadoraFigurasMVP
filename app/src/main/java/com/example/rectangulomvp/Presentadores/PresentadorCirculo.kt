package com.example.rectangulomvp.Presentadores

import com.example.rectangulomvp.Contratos.ContratoCirculo
import com.example.rectangulomvp.Modelos.ModeloCirculo

class PresentadorCirculo(private val vista: ContratoCirculo.CirculoView): ContratoCirculo.CirculoPresenter {

    private val modelo: ContratoCirculo.CirculoModel= ModeloCirculo()

    override fun areaCirculo(radio: Float){

        if(modelo.validarCirculo(radio)==true)
        {
            val area=modelo.areaCirculo(radio)
            vista.showArea(area)
        }
        else
        {
            vista.showError("El radio no puede ser negativo")
        }
    }
    override fun perimetroCirculo(radio: Float) {

        if(modelo.validarCirculo(radio)==true)
        {
            val perimetro=modelo.perimetroCirculo(radio)
            vista.showPerimetro(perimetro)
        }
        else
        {
            vista.showError("El radio no puede ser negativo")
        }
    }
}