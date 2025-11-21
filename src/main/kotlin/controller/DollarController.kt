package com.example.controller

import com.example.domain.Dollar
import com.example.usecase.CreateDollarUseCase
import com.example.usecase.GetAllDollarUseCase
import io.ktor.http.HttpStatusCode
import io.ktor.server.request.receive
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.get
import io.ktor.server.routing.post
import io.ktor.server.routing.route
import kotlinx.serialization.Serializable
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
        call.respond(dollars.map { AllDollarResponse(it.value) })
    }
}

fun Route.createDollarRoute(useCase: CreateDollarUseCase) {
    post {
        try {
            val request = call.receive<CreateDollarRequest>()
            useCase.handle(Dollar(request.value))
            call.respond(HttpStatusCode.Created)
        } catch (ex: IllegalStateException) {
            call.respond(HttpStatusCode.BadRequest)
        } catch (ex: SerializationException) {
            call.respond(HttpStatusCode.BadRequest)
        }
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
