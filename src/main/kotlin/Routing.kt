package com.example

import com.example.controller.dollarRoutes
import com.example.usecase.CreateDollarUseCase
import com.example.usecase.GetAllDollarUseCase
import io.ktor.server.application.*
import io.ktor.server.routing.*

fun Application.configureRouting() {
    val getAllDollarUseCase = GetAllDollarUseCase()
    val createDollarUseCase = CreateDollarUseCase()

    routing {
        dollarRoutes(getAllDollarUseCase, createDollarUseCase)
    }
}
