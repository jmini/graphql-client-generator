package fr.jmini.gqlcg.schema

import java.io.IOException
import java.net.ConnectException
import java.net.URI
import java.nio.file.Files
import java.nio.file.Path
import kotlin.system.exitProcess

/**
 * Writes the schema of a server to a file.
 *
 * Arguments: URL of the server, then the file. The value of the environment variable `GRAPHQL_AUTHORIZATION`, if it is set, is sent as
 * header `Authorization`: this way, a token is not in the history of the commands.
 */
object DownloadSchema {
    @JvmStatic
    fun main(args: Array<String>) {
        if (args.size != 2) {
            System.err.println("Usage: DownloadSchema <url> <file>")
            exitProcess(1)
        }
        val headers = System.getenv("GRAPHQL_AUTHORIZATION")?.let { mapOf("Authorization" to it) }.orEmpty()
        val file = Path.of(args[1])
        file.toAbsolutePath().parent.let(Files::createDirectories)
        val schema =
            try {
                Schemas.introspect(URI(args[0]), headers)
            } catch (e: ConnectException) {
                System.err.println("No server answers at ${args[0]}")
                exitProcess(1)
            } catch (e: IOException) {
                System.err.println(e.message)
                exitProcess(1)
            }
        Files.writeString(file, schema)
        println("Schema written to $file")
    }
}
