package org.salon.finder.console.main

import mu.KotlinLogging
import org.salon.finder.console.models.salonModel

private val logger = KotlinLogging.logger {}
val salons = ArrayList<salonModel>()
var salon = salonModel()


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
    salon.name = readLine()!!
    print("Enter a Salon type:")
    salon.type = readLine()!!
    println("You have confirmed ${salon.name} to be a ${salon.type} salon")

    if (salon.name.isNotEmpty() && salon.type.isNotEmpty()) {
        salons.add(salon.copy())
        logger.info("Salon Added : [ $salon ]")
    }
    else
        logger.info("Placemark Not Added")

}

fun updateSalon() {
    println("updating Salon")
    println()
    print("Enter the fixed name for [ ${salon.name} ] : ")
    salon.name = readLine()!!
    print("Enter the right description for [ ${salon.type} ] : ")
    salon.type = readLine()!!
    println("You have updated the salon name to be ${salon.name} that works with $salon.type ")
}

fun listSalons() {
    println("You Chose List All Placemarks")
    println()
    salons.forEach {println("$it")}
}





fun deleteSalon() {
    println("You Chose to delete a salon")
}