package com.pucetec.cityparking.services

import com.pucetec.cityparking.models.entities.Parking
import com.pucetec.cityparking.exceptions.*
import com.pucetec.cityparking.repositories.ParkingRepository
import org.springframework.stereotype.Service
import java.time.LocalDateTime
import java.time.temporal.ChronoUnit

@Service
class ParkingService(
    private val parkingRepository: ParkingRepository
) {
    companion object {
        private const val MAX_CAPACITY = 20
        private const val MAX_HOURS = 8L
        private const val PLATE_PATTERN = "^[A-Z]{3}-\\d{4}$"
        private val BLACKLISTED_PLATES = setOf("AAA-0001", "BBB-0002")
    }

    private val plateRegex = Regex(PLATE_PATTERN)

    fun registerEntry(plate: String, ownerName: String): Parking {
        validatePlateFormat(plate)
        validateBlacklistedPlate(plate)
        validateParkingCapacity()
        validateDuplicatePlate(plate)

        val parkingEntry = Parking(
            plate = plate,
            ownerName = ownerName,
            entryTime = LocalDateTime.now()
        )

        return parkingRepository.save(parkingEntry)
    }

    fun findByPlate(plate: String): Parking {
        return parkingRepository.findByPlate(plate) ?: throw CarNotFoundException(plate)
    }

    fun registerExit(plate: String) {
        val entry = findByPlate(plate)
        validateParkingTime(entry)
        parkingRepository.delete(entry)
    }

    private fun validatePlateFormat(plate: String) {
        if (!plateRegex.matches(plate)) {
            throw InvalidPlateFormatException(plate)
        }
    }

    private fun validateBlacklistedPlate(plate: String) {
        if (plate in BLACKLISTED_PLATES) {
            throw BlacklistedPlateException(plate)
        }
    }

    private fun validateParkingCapacity() {
        if (parkingRepository.countByPlateIsNotNull() >= MAX_CAPACITY) {
            throw ParkingFullException(String())
        }
    }

    private fun validateDuplicatePlate(plate: String) {
        if (parkingRepository.findByPlate(plate) != null) {
            throw CarAlreadyParkedException(plate)
        }
    }

    private fun validateParkingTime(entry: Parking) {
        val hoursParked = ChronoUnit.HOURS.between(entry.entryTime, LocalDateTime.now())
        if (hoursParked > MAX_HOURS) {
            throw ParkingTimeExceededException(entry.plate)
        }
    }
}
