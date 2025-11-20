package com.example.controller

import com.example.domain.Dollar
import com.example.usecase.CreateDollarUseCase
import com.example.usecase.GetAllDollarUseCase
import kotlinx.serialization.Serializable

class DollarController {
    val getAllDollarUseCase = GetAllDollarUseCase()
    val createDollarUseCase = CreateDollarUseCase()

    fun getAllDollars(): List<AllDollarResponse> {
        val dollars = getAllDollarUseCase.handle()
        return dollars.map {
            AllDollarResponse(it.value)
        }
    }

    fun createDollar(request: CreateDollarRequest) {
        createDollarUseCase.handle(Dollar(request.value))
    }
}

@Serializable
data class AllDollarResponse(
    val value: Int,
)

@Serializable
data class CreateDollarRequest(
    val value: Int,
)
