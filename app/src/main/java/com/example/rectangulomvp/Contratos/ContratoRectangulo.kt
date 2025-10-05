package com.example.rectangulomvp.Contratos
interface ContratoRectangulo {

        interface RectanguloView{
            fun showArea(area: Float)
            fun showPerimetro(perimetro: Float)
            fun showTipoRectangulo(tipo: String)
            fun showError(msg: String)
        }
        interface RectanguloModel{

            fun calcularArea(lado1: Float, lado2: Float): Float
            fun calcularPerimetro(lado1: Float, lado2: Float): Float
            fun calcularTipoRectangulo(lado1: Float, lado2: Float): String
            fun validarRectangulo(lado1: Float, lado2: Float):Boolean
        }
        interface RectanguloPresenter{

            fun calcularArea(lado1: Float, lado2: Float)
            fun calcularPerimetro(lado1: Float, lado2: Float)
            fun calcularTipoRectangulo(lado1: Float, lado2: Float)
        }
}