package fr.jmini.gqlcg.schema

import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility
import com.fasterxml.jackson.annotation.PropertyAccessor
import com.fasterxml.jackson.databind.DeserializationFeature
import com.fasterxml.jackson.databind.ObjectMapper
import com.fasterxml.jackson.databind.SerializationFeature
import fr.jmini.gql.schema.model.IntrospectionResponse
import fr.jmini.gql.schema.model.Schema
import java.io.IOException
import java.net.URI
import java.net.http.HttpClient
import java.net.http.HttpRequest
import java.net.http.HttpResponse
import java.nio.file.Files
import java.nio.file.Path

/** Gets the schema of a server, and reads it. */
object Schemas {
    private val MAPPER =
        ObjectMapper()
            .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false)
            .configure(SerializationFeature.INDENT_OUTPUT, true)
            .setVisibility(PropertyAccessor.ALL, Visibility.NONE)
            .setVisibility(PropertyAccessor.FIELD, Visibility.ANY)

    /** Reads the response of an introspection query: `{"__schema": ..}`, or the same in `data`. */
    @JvmStatic
    fun parse(json: String): Schema {
        val response = MAPPER.readTree(json)
        val schema = MAPPER.treeToValue(response.path("data").takeIf { it.isObject } ?: response, IntrospectionResponse::class.java).schema
        return requireNotNull(schema) { "This JSON is not the response of an introspection query" }
    }

    @JvmStatic
    fun read(file: Path): Schema = parse(Files.readString(file))

    /**
     * Reads a schema which is in a library, for example next to its builders.
     *
     * @param owner a class of this library
     * @param name of the resource: with `/` at the start from the root, otherwise relative to the package of [owner]
     */
    @JvmStatic
    fun readResource(
        owner: Class<*>,
        name: String,
    ): Schema = parse(requireNotNull(owner.getResource(name)) { "No resource '$name' next to ${owner.name}" }.readText())

    /**
     * Sends the introspection query to a server, and returns the schema as formatted JSON, which [parse] can read.
     *
     * @param headers for example `Authorization`
     */
    @JvmStatic
    @JvmOverloads
    fun introspect(
        endpoint: URI,
        headers: Map<String, String> = emptyMap(),
    ): String {
        val body = MAPPER.writeValueAsString(mapOf("query" to checkNotNull(javaClass.getResource("introspection.graphql")).readText()))
        val request = HttpRequest.newBuilder(endpoint).header("Content-Type", "application/json").POST(HttpRequest.BodyPublishers.ofString(body))
        headers.forEach(request::header)
        val response = HttpClient.newHttpClient().send(request.build(), HttpResponse.BodyHandlers.ofString())
        if (response.statusCode() != 200) throw IOException("The server $endpoint answered with the status ${response.statusCode()}")
        val json = MAPPER.readTree(response.body())
        if (!json.path("data").path("__schema").isObject) throw IOException("The server $endpoint refused the introspection query: ${json.path("errors")}")
        return MAPPER.writeValueAsString(json.path("data")) + "\n"
    }
}
