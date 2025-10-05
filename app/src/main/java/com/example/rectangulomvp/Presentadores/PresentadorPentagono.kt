package com.example.rectangulomvp.Presentadores

import com.example.rectangulomvp.Contratos.ContratoPentagono
import com.example.rectangulomvp.Modelos.ModeloPentagono

class PresentadorPentagono(private val vista: ContratoPentagono.PentagonoView): ContratoPentagono.PentagonoPresenter {

    private val modelo: ContratoPentagono.PentagonoModel = ModeloPentagono()

    override fun areaPentagono(lado: Float, apotema: Float) {
        if(modelo.validarPentagono(lado)==true){

            if(modelo.validarPentagono(apotema)==true) {
                val area = modelo.areaPentagono(lado, apotema)
                vista.showArea(area)
            }
            else
            {
                vista.showError("Lado o apotema no valido")
            }
        }
        else
        {
            vista.showError("Lado o apotema no valido")
        }
    }

    override fun perimetroPentagono(lado: Float) {
        if(modelo.validarPentagono(lado)==true)
        {
            val perimetro = modelo.perimetroPentagono(lado)
            vista.showPerimetro(perimetro)
        }
        else{
            vista.showError("Lado no valido")
        }
    }
}