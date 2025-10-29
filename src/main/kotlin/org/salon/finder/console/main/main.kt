package org.salon.finder.console.main

import mu.KotlinLogging

private val logger = KotlinLogging.logger {}

fun main() {
    println("Salon finder Kotlin App Version 1.0")
    logger.info { "Launching Salon Finder Console App" }

    var input: Int

    input = menu()
    do {
        input = menu()
        when(input) {
            1 -> println("You Chose to Add Salon")
            2 -> println("You Chose to Update Salon")
            3 -> println("You Chose to List all Salons")
            4 -> println("You Chose to Delete a Salon")
            -1 -> println("Exiting App")
            else -> println("Invalid Option")
        }
        println()
    } while (input != -1)
    logger.info { "Shutting Down Salon Finder Console App" }
}
fun menu() : Int {

    var option : Int
    var input: String? = null

    println("Main Menu")
    println(" 1. Add Salon")
    println(" 2. Update Salon")
    println(" 3. List All Salon")
    println(" 4. Delete Salon")
    println("-1. Exit")
    println()
    print("Enter an integer : ")
    input = readLine()!!
    option = if (input.toIntOrNull() != null && !input.isEmpty())
    input.toInt()
    else
        -9

    return option
}
fun addSalon(){
    println("You Chose Add Salon")
}

fun updateSalon() {
    println("You Chose Update Salon")
}

fun listSalons() {
    println("You Chose List All Placemarks")
}
fun deleteSalon() {
    println("You Chose to delete a salon")
}