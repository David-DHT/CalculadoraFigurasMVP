package com.example.rectangulomvp.Modelos
import com.example.rectangulomvp.Contratos.ContratoRectangulo


class ModeloRectangulo:ContratoRectangulo.RectanguloModel {
    override fun calcularArea(lado1: Float, lado2: Float): Float {
        val area: Float=lado1*lado2;
        return area;
    }

    override fun calcularPerimetro(lado1: Float, lado2: Float): Float {
        val perimetro:Float=(2*lado1)+(2*lado2);
        return perimetro;
    }

    override fun calcularTipoRectangulo(lado1: Float, lado2: Float): String {
        if(lado1==lado2)
            return "Cuadrado";
        else
            return "Rectangulo"
    }

    override fun validarRectangulo(lado1: Float, lado2: Float): Boolean {
        if(lado1>0 && lado2>0)
            return true;
        else
            return false;
    }
}