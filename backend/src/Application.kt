import database.DatabaseFactory

fun main() {

    DatabaseFactory.init()

    embeddedServer(Netty, port = 8086) {
        routing {

            get("/") {
                call.respondText("Smart Device API Running")
            }

            get("/devices") {
                call.respond(
                    listOf(
                        Device(
                            1,
                            "Android Phone",
                            85,
                            true,
                            true
                        )
                    )
                )
            }
        }
    }.start(wait = true)
}