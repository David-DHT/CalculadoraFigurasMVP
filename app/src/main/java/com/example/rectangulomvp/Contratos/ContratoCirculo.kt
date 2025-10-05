package com.example.rectangulomvp.Contratos

interface ContratoCirculo {

    interface CirculoView{
        fun showArea(area: Float)
        fun showPerimetro(perimetro: Float)
        fun showError(msg: String)
    }
    interface CirculoModel{
        fun areaCirculo(radio: Float): Float
        fun perimetroCirculo(radio: Float): Float
        fun validarCirculo(radio: Float):Boolean
    }
    interface CirculoPresenter{
        fun areaCirculo(radio: Float)
        fun perimetroCirculo(radio: Float)
    }
}