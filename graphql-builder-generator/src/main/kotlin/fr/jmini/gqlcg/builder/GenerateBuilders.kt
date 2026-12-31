package fr.jmini.gqlcg.builder

import fr.jmini.gqlcg.schema.Schemas
import java.nio.file.Files
import java.nio.file.Path
import kotlin.io.path.isDirectory
import kotlin.io.path.name
import kotlin.system.exitProcess

/**
 * Writes the builders of a schema to a source folder.
 *
 * Arguments: file of the schema, source folder, package, name of the class to start with, then the corrections of the scalars, for
 * example `Board.id=BoardID`. It does not delete a file which is not generated any more, but gives its name.
 */
object GenerateBuilders {
    @JvmStatic
    fun main(args: Array<String>) {
        if (args.size < 4 || args.drop(4).any { '=' !in it }) {
            System.err.println("Usage: GenerateBuilders <schema file> <source folder> <package> <root class> [<type>.<field>=<scalar> ..]")
            exitProcess(1)
        }
        val (schema, folder, packageName, rootName) = args
        val corrections = args.drop(4).associate { it.substringBefore('=') to it.substringAfter('=') }
        val files = BuilderGenerator(Schemas.read(Path.of(schema)), packageName, rootName, corrections).generate()
        val written = files.count { it.writeTo(Path.of(folder)) }
        println("${files.size} files generated, $written changed in $folder")
        val target = Path.of(folder, packageName.replace('.', '/'))
        val names = files.map { it.path.substringAfterLast('/') }.toSet()
        check(target.isDirectory())
        Files.list(target).use { stream -> stream.filter { it.name.endsWith(".java") && it.name !in names }.sorted().forEach { println("Not generated any more, to delete: $it") } }
    }
}
