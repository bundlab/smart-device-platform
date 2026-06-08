import io.ktor.server.application.*
import io.ktor.server.engine.*
import io.ktor.server.netty.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun main() {
    embeddedServer(Netty, port = 8086) {
        routing {
            get("/") {
                call.respondText("Smart Device API Running")
            }

            get("/devices") {
                call.respondText("""
                    [
                        {
                            "id": 1,
                            "deviceName": "Android Phone",
                            "battery": 85
                        }
                    ]
                """.trimIndent())
            }
        }
    }.start(wait = true)
}
