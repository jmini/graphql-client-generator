package fr.jmini.gqlcg.client

import fr.jmini.genovify.core.SourceFile
import fr.jmini.gql.schema.model.Schema
import fr.jmini.gqlcg.query.SelectedOperations

/**
 * Writes each selected operation in a file `<name>.graphql`, for any client which sends a GraphQL document.
 *
 * Spring for GraphQL reads the ones of the folder `graphql-documents` with `documentName("<name>")`.
 */
class DocumentGenerator
    @JvmOverloads
    constructor(
        private val schema: Schema,
        private val folder: String = "graphql-documents",
    ) {
        fun generate(selected: SelectedOperations): List<SourceFile> = OperationDocuments(schema).of(selected).map { SourceFile("$folder/${it.name}.graphql", it.text) }

        /**
         * Writes the variables of each selected operation in a file `<name>.variables.json`, to try it in an editor such as GraphiQL. An operation without variable has none.
         *
         * The values are the types, to replace: `"<ID!>"`. Remove the optional variables that you do not need, their type has no `!` at the end.
         */
        fun generateVariables(selected: SelectedOperations): List<SourceFile> {
            val variables = OperationVariables(Selections(schema))
            return OperationDocuments(schema).of(selected).filter { it.variables.isNotEmpty() }.map { SourceFile("$folder/${it.name}.variables.json", variables.json(it.variables)) }
        }
    }
