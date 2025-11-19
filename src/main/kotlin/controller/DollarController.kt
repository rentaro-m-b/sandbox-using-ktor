package com.example.controller

import kotlinx.serialization.Serializable


class DollarController {

}

@Serializable
data class AllDollarResponse(
    val value: Int,
)

@Serializable
data class CreateDollarRequest(
    val value: Int,
)
