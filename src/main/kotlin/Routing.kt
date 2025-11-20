package com.example

import com.example.controller.CreateDollarRequest
import com.example.controller.DollarController
import com.example.domain.Dollar
import com.example.infra.DollarRepositoryImpl
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import kotlinx.serialization.SerializationException

fun Application.configureRouting() {
    val controller = DollarController()

    routing {
        get("/dollars") {
            call.respond(controller.getAllDollars())
        }

        post("/dollars") {
            try {
                val request = call.receive<CreateDollarRequest>()
                controller.createDollar(request)
                call.respond(HttpStatusCode.Created)
            } catch (ex: IllegalStateException) {
                call.respond(HttpStatusCode.BadRequest)
            } catch (ex: SerializationException) {
                call.respond(HttpStatusCode.BadRequest)
            }
        }
    }
}
