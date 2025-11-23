package com.example.controller

import com.example.domain.Dollar
import com.example.usecase.CreateDollarUseCase
import com.example.usecase.GetAllDollarUseCase
import io.ktor.http.HttpStatusCode.Companion.BadRequest
import io.ktor.http.HttpStatusCode.Companion.Created
import io.ktor.http.HttpStatusCode.Companion.OK
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import kotlinx.serialization.SerializationException

fun Route.dollarRoutes(
    getAllDollarUseCase: GetAllDollarUseCase,
    createDollarUseCase: CreateDollarUseCase,
) {
    route("/dollars") {
        getAllDollarRoute(getAllDollarUseCase)
        createDollarRoute(createDollarUseCase)
    }
}

fun Route.getAllDollarRoute(useCase: GetAllDollarUseCase) {
    get {
        val dollars = useCase.handle()
        call.response.status(OK)
        call.respond(dollars.map { AllDollarResponse(it.value) })
    }
}

fun Route.createDollarRoute(useCase: CreateDollarUseCase) {
    post {
        try {
            val request = call.receive<CreateDollarRequest>()
            useCase.handle(Dollar(request.value))
            call.respond(Created)
        } catch (ex: IllegalStateException) {
            call.respond(BadRequest)
        } catch (ex: SerializationException) {
            call.respond(BadRequest)
        }
    }
}
