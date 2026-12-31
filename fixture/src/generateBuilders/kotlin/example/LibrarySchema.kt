package example

import com.fasterxml.jackson.databind.ObjectMapper
import fr.jmini.gql.schema.model.Schema
import fr.jmini.gqlcg.schema.Schemas
import graphql.GraphQL
import graphql.introspection.IntrospectionQuery
import graphql.schema.idl.MockedWiringFactory
import graphql.schema.idl.RuntimeWiring
import graphql.schema.idl.SchemaGenerator
import graphql.schema.idl.SchemaParser

object LibrarySchema {
    val schema: Schema by lazy {
        val wiring = RuntimeWiring.newRuntimeWiring().wiringFactory(MockedWiringFactory()).build()
        val definition = checkNotNull(javaClass.getResource("/library.graphql")).readText()
        val schema = SchemaGenerator().makeExecutableSchema(SchemaParser().parse(definition), wiring)
        val response = GraphQL.newGraphQL(schema).build().execute(IntrospectionQuery.INTROSPECTION_QUERY)
        Schemas.parse(ObjectMapper().writeValueAsString(response.getData<Any>()))
    }
}
