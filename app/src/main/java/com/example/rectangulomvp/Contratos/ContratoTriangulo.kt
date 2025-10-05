package com.example.rectangulomvp.Contratos

interface ContratoTriangulo {

    interface Modelo {
        fun area(l1: Float, l2: Float, l3: Float): Float
        fun perimetro(l1: Float, l2: Float, l3: Float): Float
        fun tipo(l1: Float, l2: Float, l3: Float): String
        fun valida (l1: Float, l2: Float, l3: Float): Boolean
    }
        interface Vista{
            fun showArea(a:Float)
            fun showPerimetro(p:Float)
            fun showTipo(t:String)
            fun showError(msg: String)
    }
    interface Presentador{
        fun area(l1: Float, l2: Float, l3: Float)
        fun perimetro(l1: Float, l2: Float, l3: Float)
        fun tipo(l1: Float, l2: Float, l3: Float)
    }
}