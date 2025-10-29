package org.salon.finder.console.main

import mu.KotlinLogging

private val logger = KotlinLogging.logger {}


var salonN = ""
var salonT = ""


fun main() {
    println("Salon finder Kotlin App Version 1.0")
    logger.info { "Launching Salon Finder Console App" }

    var input: Int


    do {
        input = menu()
        when(input) {
            1 -> addSalon()
            2 -> updateSalon()
            3 -> listSalons()
            4 -> deleteSalon()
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


    println("Adding Salon")
    println()
    print("Enter a Salon Name:")
    salonN = readLine()!!
    print("Enter a Salon type:")
    salonT = readLine()!!
    println("You have confirmed $salonN to be a $salonT salon")


}

fun updateSalon() {
    println("updating Salon")
    println()
    print("Enter the fixed name for [ $salonN ] : ")
    salonN = readLine()!!
    print("Enter the right desctiption for [ $salonT ] : ")
    salonT = readLine()!!
    println("You have updated the salon name to be $salonN that works with $salonT ")
}

fun listSalons() {
    println("You Chose List All Placemarks")
}
fun deleteSalon() {
    println("You Chose to delete a salon")
}