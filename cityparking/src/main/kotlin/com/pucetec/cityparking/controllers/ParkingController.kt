package com.pucetec.cityparking.controllers

import com.pucetec.cityparking.models.entities.Parking
import com.pucetec.cityparking.services.ParkingService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/parking")
class ParkingController(
    private val parkingService: ParkingService
) {

    @PostMapping("/entry")
    fun registerEntry(
        @RequestParam plate: String,
        @RequestParam ownerName: String
    ): ResponseEntity<Parking> {
        val parking = parkingService.registerEntry(plate, ownerName)
        return ResponseEntity.status(HttpStatus.CREATED).body(parking)
    }

    @GetMapping("/search")
    fun findByPlate(
        @RequestParam plate: String
    ): ResponseEntity<Parking> {
        val parking = parkingService.findByPlate(plate)
        return ResponseEntity.ok(parking)
    }

    @PostMapping("/exit")
    fun registerExit(
        @RequestParam plate: String
    ): ResponseEntity<Void> {
        parkingService.registerExit(plate)
        return ResponseEntity.noContent().build()
    }
}
