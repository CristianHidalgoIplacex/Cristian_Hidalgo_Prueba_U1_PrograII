package com.example.cristian_hidalgo_prueba_u1.modelo

class CuentaMesa (){
   val itemMesa=mutableListOf<ItemMesa>()
   var aceptaPropina:Boolean=false

    fun agregarItem(item:ItemMesa){
        itemMesa.add(item)
    }
    fun calcularTotalSinPropina(): Int {
        var total=0
        for (item in itemMesa){
            total += item.calcularSubtotal()
        }
        return total
    }
    fun calcularPropina():Int{
        var propina:Int=0

        if(aceptaPropina){
            propina= (calcularTotalSinPropina()*0.10).toInt()
        }else{
            propina=0
        }
        return propina
    }
    fun calcularTotalConPropina():Int{
        var total:Int=0
        total=calcularPropina()+calcularTotalSinPropina()
        return total
    }
}