package com.pucetec.cityparking.models.entities

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Table
import java.time.LocalDateTime

@Entity
@Table(name = "parking")
data class Parking(
    @Column(nullable = false, unique = true)
    val plate: String,
    @Column(name = "owner_name", nullable = false)
    val ownerName: String,
    @Column(name = "entry_time", nullable = false)
    val entryTime: LocalDateTime,
) : BaseEntity()
