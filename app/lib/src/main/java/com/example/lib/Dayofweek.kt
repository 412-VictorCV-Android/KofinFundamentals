package com.example.lib
/*
*Escribir un programa que me muestre en consola los dias de la semana
* y si es sabado o domingo que escriba Fin de semana.....
 */
fun main(){
    //Ctrl K ctrl c
    //Ctrl K U
    val dayOfWeek = 2
    if(dayOfWeek == 1){
        println("Es lunes")
    }else if(dayOfWeek == 2){
        println("Es martes")
    }
    when(dayOfWeek){
        1 -> println("Es lunes")
        2 -> {
            println("Es martes")
            println("Haciendo cositas")
        }
        3 -> println("Es miercoles")
        4 -> println("Es jueves")
        5 -> println("Es viernes")
        6,7 -> println("Es fin de semana")
        else ->println("No es fin de semana")
    }
}