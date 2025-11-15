package com.pucetec.cityparking.repositories

import com.pucetec.cityparking.models.entities.Parking
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface ParkingRepository : JpaRepository<Parking, Long> {
    fun findByPlate(plate: String): Parking?
    fun countByPlateIsNotNull(): Long
}
