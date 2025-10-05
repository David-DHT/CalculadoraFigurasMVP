package com.example.rectangulomvp.Contratos

interface ContratoPentagono {

    interface PentagonoView{

        fun showArea(area: Float)
        fun showPerimetro(perimetro: Float)
        fun showError(msg: String)
    }
    interface PentagonoModel{

        fun areaPentagono(lado: Float, apotema:Float): Float
        fun perimetroPentagono(lado: Float): Float
        fun validarPentagono(value: Float):Boolean
    }
    interface PentagonoPresenter{
        fun areaPentagono(lado: Float, apotema:Float)
        fun perimetroPentagono(lado: Float)
    }
}