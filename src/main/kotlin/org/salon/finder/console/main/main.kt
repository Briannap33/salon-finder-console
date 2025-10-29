package org.salon.finder.console.main

import mu.KotlinLogging
import org.salon.finder.console.models.salonMemStore
import org.salon.finder.console.models.salonModel

private val logger = KotlinLogging.logger {}
val salons = salonMemStore()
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
            5 -> findSalon()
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
    println(" 5. Find Salon")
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
        logger.info("Salon Not Added")

}

fun updateSalon() {
    println("updating Salon")
    println()
    listSalons()
    var searchId = getId()
    val aSalon = search(searchId)
    val tempName : String?
    val tempType : String?

    if(aSalon != null) {
        print("Enter a new name for [ " + aSalon.name + " ] : ")
        tempName= readLine()!!
        print("Enter a Salon Type for [ " + aSalon.type + " ] : ")
        tempType = readLine()!!

        if (tempName.isNotEmpty() && tempType.isNotEmpty()) {
            aSalon.name = tempName
            aSalon.type = tempType
            println(
                "You updated [ " + aSalon.name + " ] for salon name " +
                        "and [ " + aSalon.type + " ] for type of salon")
            println("\nSalon Updated : [ $aSalon ]")
        }
        else
            println("\nSalon Not Updated...")
    }
    else
        println("\nSalon Not Updated...")
}

fun listSalons() {
    println("You Chose List All Salons")
    println()
    salons.forEach {println("$it")}
}


fun deleteSalon() {
    println("You Chose to delete a salon")
}

fun findSalon() {

    var searchId = getId()
    val aSalon = search(searchId)

    if(aSalon != null)
        println("Salon Details [ $aSalon ]")
    else
        println("Salon Not Found...")
}

fun getId() : Long {
    var strId : String?
    var searchId : Long

    print("Enter id to Search/Update a salon : ")
    strId = readLine()!!
    searchId = if (strId.toLongOrNull() != null && !strId.isEmpty())
        strId.toLong()
    else
        -9
    return searchId
}


fun search(id: Long) : salonModel? {
    var foundSalon: salonModel? = salons.find { p -> p.id == id }
    return foundSalon
}


