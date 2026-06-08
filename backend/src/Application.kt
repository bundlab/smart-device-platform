fun main(args: Array<String>) {
    io.ktor.server.netty.EngineMain.main(args)
}

fun Application.module() {

    install(ContentNegotiation) {
        json()
    }

    routing {

        get("/") {
            call.respondText("Smart Device API Running")
        }

        get("/devices") {

            val list = listOf(
                Device(
                    1,
                    "Android Phone",
                    85,
                    true,
                    true
                )
            )

            call.respond(list)
        }
    }
}