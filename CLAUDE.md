# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project

GraphQL Client Generator (`fr.jmini.graphql-client-generator`, GitHub `jmini/graphql-client-generator`): generates Java builders from a GraphQL schema, and
clients from the queries written with these builders. Public repository. The four steps (get the schema, generate the
builders, write the queries, generate the client) are explained in `docs/user-guide.adoc`.

**Read `docs/adr/` before changing what a record covers.** Correct or complete a record when the code evolves, without changing its decision. A changed decision is a new record that supersedes the old one, except if it is not in a release yet.

The build is made of convention plugins, each `build.gradle` lists the ones it uses: the published ones [`fr.jmini.gradle.*`](https://jmini.github.io/gradle-conventions/), and `buildlogic.examples-conventions`, the one of this project, in `build-logic/`. The versions are in `gradle/libs.versions.toml`.

## Commands

```
./gradlew build                                   # compile + tests
./gradlew spotlessApply                           # format the code, checked by build
./gradlew :fixture:check                          # tests of the generators on a real server
./gradlew --continue generateBuilders             # update the generated builders
./gradlew --continue generateClients              # update the generated clients
./gradlew checkMavenExample                       # the steps of the example with Maven, part of build
./gradlew asciidoctor                             # docs/ -> build/docs/html5/index.html, fails on a missing include or a broken link
```

The Java code is written with [Genovify](https://jmini.github.io/genovify/) (`fr.jmini.genovify`). The modules are listed in `docs/architecture.adoc`.

## Rules

- `graphql-builder-api` is what the generated builders need: Java, no dependency.
- A function of a builder which is not a field starts with `$_` (ADR 4).
- An error of a query says where (`'library.books'`) and which hint solves it. `GenerateClientsTest` checks the messages.
- The clients for SmallRye and Spring have the same model (`ModelGenerator`). A difference between them goes to `ModelAnnotations`.
- The generated code for Spring must work with Spring Boot 3 and 4: `SpringClientTest` runs with both (`spring3Test`, `spring4Test`).
- The generators do not know the examples. A new case of the schema goes to `fixture/src/generateBuilders/resources/library.graphql`.

## Documentation

- A reader can start with any page of `docs/`, except the decision records. Its first lines say what the page is for, and what the schema, the builders, the queries and
  the client are, in one or two sentences, with `_overview.adoc` if a diagram helps. The details are links, not copies.
- Name the things (schema, builders, queries, client), do not number the steps.
- One word for one thing: a _simple field_ has a value (a scalar or an enum), a _selection_ is the list of the fields of a type, an _operation_ is a query or a mutation, a _hint_ is given
  with `$_hints(..)`, the _client_ is what a program calls, written by a _generator of the client_ ("output" is only used in the decision records).
- `user-guide` has nothing optional: an option goes to `queries` or `outputs`.
- A decision record starts with its status and its date. The words that it needs are defined at the start of its section "Context". It does not present the project: the index of the records does.
- An example of code is included from code which the build compiles: `GuideQueries` and `GuideLibraryQueries` of `fixture`, `examples/`. In the text, write a lambda as `+..+`,
  otherwise Asciidoctor changes its arrow.
- After a change of a setup, and before a release, follow `user-guide`, `outputs` and `case-study-gitlab` from the rendered page, in an empty folder, with each build tool, with Java 17 and with only a newer one.
  The build does not run the setup of `case-study-gitlab`, nor the commands.

## Generated files

- The builders, the clients and the documents are committed. The tasks which write them **update the files, then fail** when something changed.
  Inspect `git diff`, then run again: the second run passes if the output is stable.
- Never edit a generated file. They have the format of Spotless: on a failure of `spotlessCheck`, change the generator.
- The examples of `docs/user-guide.adoc` are included from `examples/countries`, which is written as the project of a user: a separate build with a `pom.xml`, a `build.gradle` and the headers of JBang, no test which generates. The other pages include `GuideQueries` (superheroes) and `GuideLibraryQueries` (a library) of `fixture`.
- `examples/countries-quarkus` and `examples/countries-spring` are the same project with Quarkus and with the client for Spring, for `docs/outputs.adoc`. Their schema, `CountriesQueries` and builders are copies.
- `fixture` also checks that the generated files of the examples are up to date. `buildlogic.examples-conventions` does their steps with Maven.
- The guide includes `GenerateClient.java` and `Main.java` by line numbers: the first lines are the header of JBang.
- The steps of the example on the real server: `./gradlew :countries:codegen:downloadSchema`, `./gradlew :countries:app:run`, `./gradlew :countries-quarkus:app:quarkusRun`, `./gradlew :countries-spring:app:bootRun`. No task of `build` needs it.
