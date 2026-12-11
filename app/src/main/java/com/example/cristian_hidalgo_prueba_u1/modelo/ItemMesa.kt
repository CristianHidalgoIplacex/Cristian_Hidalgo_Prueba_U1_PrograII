package com.example.cristian_hidalgo_prueba_u1.modelo

class ItemMesa (cantidad:Int, ItemMenu:ItemMenu){
    var cantidad=cantidad
    val itemMenu=ItemMenu

    fun calcularSubtotal():Int{
        val total:Int=itemMenu.precio*cantidad
        return total
    }
}

