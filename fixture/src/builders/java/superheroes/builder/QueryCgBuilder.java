package superheroes.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Query root
 */
public class QueryCgBuilder extends CgTypeBuilder<QueryCgBuilder> {

    public QueryCgBuilder() {
        super("Query");
    }

    /**
     * Get all cities.
     */
    public QueryCgBuilder allCities(Consumer<CityCgBuilder> selection) {
        return $_field("allCities", new CityCgBuilder(), selection);
    }

    /**
     * Get all cities.
     */
    public QueryCgBuilder allCities(CityCgBuilder selection) {
        return $_field("allCities", selection);
    }

    /**
     * Get all cities.
     */
    public QueryCgBuilder allCities(Consumer<CityCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("allCities", new CityCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Get all cities.
     */
    public QueryCgBuilder allCities(CityCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("allCities", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Get all superheroes.
     */
    public QueryCgBuilder allSuperheroes(Consumer<SuperheroCgBuilder> selection) {
        return $_field("allSuperheroes", new SuperheroCgBuilder(), selection);
    }

    /**
     * Get all superheroes.
     */
    public QueryCgBuilder allSuperheroes(SuperheroCgBuilder selection) {
        return $_field("allSuperheroes", selection);
    }

    /**
     * Get all superheroes.
     */
    public QueryCgBuilder allSuperheroes(Consumer<SuperheroCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("allSuperheroes", new SuperheroCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Get all superheroes.
     */
    public QueryCgBuilder allSuperheroes(SuperheroCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("allSuperheroes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Get a City.
     */
    public QueryCgBuilder city(Consumer<CityCgBuilder> selection) {
        return $_field("city", new CityCgBuilder(), selection);
    }

    /**
     * Get a City.
     */
    public QueryCgBuilder city(CityCgBuilder selection) {
        return $_field("city", selection);
    }

    /**
     * Get a City.
     */
    public QueryCgBuilder city(Consumer<CityCgBuilder> selection, Consumer<CityArgs> options) {
        return $_field("city", new CityCgBuilder(), selection, new CityArgs(), options);
    }

    /**
     * Get a City.
     */
    public QueryCgBuilder city(CityCgBuilder selection, Consumer<CityArgs> options) {
        return $_field("city", selection, new CityArgs(), options);
    }

    /**
     * Get a super hero.
     */
    public QueryCgBuilder superhero(Consumer<SuperheroCgBuilder> selection) {
        return $_field("superhero", new SuperheroCgBuilder(), selection);
    }

    /**
     * Get a super hero.
     */
    public QueryCgBuilder superhero(SuperheroCgBuilder selection) {
        return $_field("superhero", selection);
    }

    /**
     * Get a super hero.
     */
    public QueryCgBuilder superhero(Consumer<SuperheroCgBuilder> selection, Consumer<SuperheroArgs> options) {
        return $_field("superhero", new SuperheroCgBuilder(), selection, new SuperheroArgs(), options);
    }

    /**
     * Get a super hero.
     */
    public QueryCgBuilder superhero(SuperheroCgBuilder selection, Consumer<SuperheroArgs> options) {
        return $_field("superhero", selection, new SuperheroArgs(), options);
    }

    /**
     * Arguments of <code>city</code>. The required ones are always parameters of the method.
     */
    public static class CityArgs extends CgFieldBuilder<CityArgs> {

        public CityArgs $_addAllArgs() {
            $_arg("cityId");
            return this;
        }

        public CityArgs cityId() {
            return $_arg("cityId");
        }

        public CityArgs cityId(Consumer<CgArgBuilder> options) {
            return $_arg("cityId", options);
        }
    }

    /**
     * Arguments of <code>superhero</code>. The required ones are always parameters of the method.
     */
    public static class SuperheroArgs extends CgFieldBuilder<SuperheroArgs> {

        public SuperheroArgs $_addAllArgs() {
            $_arg("heroId");
            return this;
        }

        public SuperheroArgs heroId() {
            return $_arg("heroId");
        }

        public SuperheroArgs heroId(Consumer<CgArgBuilder> options) {
            return $_arg("heroId", options);
        }
    }
}
