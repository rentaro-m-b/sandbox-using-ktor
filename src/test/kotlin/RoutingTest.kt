import com.example.controller.CreateDollarRequest
import com.example.module
import io.ktor.client.call.*
import io.ktor.client.request.*
import io.ktor.http.*
import io.ktor.serialization.kotlinx.json.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.server.testing.*
import kotlin.test.Test
import kotlin.test.assertEquals

class RoutingTest {
    @Test
    fun allDollars() = testApplication {
        application {
            module()
        }
        val response = client.get("/dollars")
        assertEquals(HttpStatusCode.OK, response.status)
        assertEquals(
            // jsonValue
            """
                [{"value":100},{"value":110},{"value":120},{"value":150}]
            """.trimIndent(),
            response.body())
    }

    @Test
    fun addDollar() = testApplication {
        application {
            module()
        }
        val client = createClient {
            install(ContentNegotiation) {
                json()
            }
        }
        client.post("/dollars") {
            header(
                HttpHeaders.ContentType,
                ContentType.Application.Json
            )

            setBody(CreateDollarRequest(200))
        }

        val actual = client.get("/dollars")
        assertEquals(HttpStatusCode.OK, actual.status)
        assertEquals(
            // jsonValue
            """
                [{"value":100},{"value":110},{"value":120},{"value":150},{"value":200}]
            """.trimIndent(),
            actual.body())
    }
}