package org.salon.finder.console.models

interface salonStore {
    fun findAll(): List<salonModel>
    fun findOne(id: Long): salonModel?
    fun create(salon: salonModel)
    fun update(salon: salonModel)
}