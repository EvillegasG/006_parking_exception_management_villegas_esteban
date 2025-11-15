package com.pucetec.cityparking.models.responses

import java.time.LocalDateTime

data class ErrorResponse(
    val timestamp: LocalDateTime = LocalDateTime.now(),
    val status: Int,
    val message: String,
    val path: String? = null,
    val details: Map<String, String>? = null
)
