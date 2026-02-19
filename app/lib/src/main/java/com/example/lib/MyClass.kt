package com.example.lib

fun main() {
    val name : String = "Juan"
    var age : Int = 28
    age = 29

    //For
    /**
     * for(int i = 0; i<10; i++){
     *}
     *
     */
    for(i in 1..10){
    }
    for(i in 100 downTo 0 step 10){
        println(i)
    }


    // Calculadora de propinas..
    /*
    *Crea un programa que tenga un precio de comida y un
    * porcentaje de propina. El programa debe imprimir
    * cuanto es de propina y cuantro es el total a pagar
     */
    val cost = 500.0
    val percentage = 0.15
    val tip = cost * percentage
    val total = cost + tip
    println("El costo es $$total")
    println("La propina es $$tip")
}