package com.example

import com.example.controller.AllDollarResponse
import com.example.controller.CreateDollarRequest
import com.example.domain.Dollar
import com.example.infra.DollarRepositoryImpl
import io.ktor.http.HttpStatusCode
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import kotlinx.serialization.SerializationException

fun Application.configureRouting() {
    routing {
        get("/dollars") {
            val dollars = DollarRepositoryImpl.allDollars()
            call.respond(
                dollars.map {
                    AllDollarResponse(it.value)
                }
            )
        }

        post("/dollars") {
            try {
                val request = call.receive<CreateDollarRequest>()
                DollarRepositoryImpl.addDollar(Dollar(request.value))
                call.respond(HttpStatusCode.Created)
            } catch (ex: IllegalStateException) {
                call.respond(HttpStatusCode.BadRequest)
            } catch (ex: SerializationException) {
                call.respond(HttpStatusCode.BadRequest)
            }
        }
    }
}
