package com.example.controller

import kotlinx.serialization.Serializable

@Serializable
data class CreateDollarRequest(
    val value: Int,
)
