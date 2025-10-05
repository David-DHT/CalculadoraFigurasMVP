package com.example.rectangulomvp.Presentadores
import com.example.rectangulomvp.Contratos.ContratoRectangulo
import com.example.rectangulomvp.Modelos.ModeloRectangulo
class PresentadorRectangulo(private val vista:ContratoRectangulo.RectanguloView,):ContratoRectangulo.RectanguloPresenter {

    private val modelo:ContratoRectangulo.RectanguloModel=ModeloRectangulo()

    override fun calcularArea(lado1: Float, lado2: Float) {
        if(modelo.validarRectangulo(lado1,lado2))
        {
            val a=modelo.calcularArea(lado1,lado2)
            vista.showArea(a)
        }
        else{
            vista.showError("Lados no validos")
        }
    }
    override fun calcularPerimetro(lado1: Float, lado2: Float) {
        if(modelo.validarRectangulo(lado1,lado2))
        {
            val p=modelo.calcularPerimetro(lado1,lado2)
            vista.showPerimetro(p)
        }
        else{
            vista.showError("Lados no validos")
        }
    }
    override fun calcularTipoRectangulo(lado1: Float, lado2: Float) {
        if(modelo.validarRectangulo(lado1,lado2))
        {
            val t=modelo.calcularTipoRectangulo(lado1,lado2)
            vista.showTipoRectangulo(t)
        }
        else{
            vista.showError("Lados no validos")
        }
    }
}