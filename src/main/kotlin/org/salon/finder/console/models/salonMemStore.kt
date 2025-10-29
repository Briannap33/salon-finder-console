package org.salon.finder.console.models

var lastId = 0L

internal fun getId(): Long {
    return lastId++
}

class salonMemStore : salonStore {

    val salons = ArrayList<salonModel>()

    override fun findAll(): List<salonModel> {
        return salons
    }

    override fun findOne(id: Long) : salonModel? {
        var foundSalon: salonModel? = salons.find { p -> p.id == id }
        return foundSalon
    }

    override fun create(salon: salonModel) {
        salon.id = getId()
        salons.add(salon)
        logAll()
    }

    override fun update(salon: salonModel) {
        var foundSalon = findOne(salon.id!!)
        if (foundSalon != null) {
            foundSalon.name = salon.name
            foundSalon.type = salon.type
        }
    }

    internal fun logAll() {
        salons.forEach { println("${it}") }
    }
}
