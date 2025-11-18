package com.example

import com.example.controller.DollarControllerResponse
import io.ktor.server.application.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Application.configureRouting() {
    routing {
        get("/") {
            call.respondText("Hello World!")
        }

        get("/dollar") {
            call.respond(
                listOf(
                    DollarControllerResponse(100),
                    DollarControllerResponse(120),
                    DollarControllerResponse(150),
                    DollarControllerResponse(200),
                )
            )
        }
    }
}
