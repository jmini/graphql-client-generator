package countries.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class QueryCgBuilder extends CgTypeBuilder<QueryCgBuilder> {

    public QueryCgBuilder() {
        super("Query");
    }

    public QueryCgBuilder continent(Consumer<ContinentCgBuilder> selection) {
        return $_field("continent", new ContinentCgBuilder(), selection);
    }

    public QueryCgBuilder continent(ContinentCgBuilder selection) {
        return $_field("continent", selection);
    }

    public QueryCgBuilder continent(Consumer<ContinentCgBuilder> selection, Consumer<ContinentArgs> options) {
        return $_field("continent", new ContinentCgBuilder(), selection, new ContinentArgs(), options);
    }

    public QueryCgBuilder continent(ContinentCgBuilder selection, Consumer<ContinentArgs> options) {
        return $_field("continent", selection, new ContinentArgs(), options);
    }

    public QueryCgBuilder continents(Consumer<ContinentCgBuilder> selection) {
        return $_field("continents", new ContinentCgBuilder(), selection);
    }

    public QueryCgBuilder continents(ContinentCgBuilder selection) {
        return $_field("continents", selection);
    }

    public QueryCgBuilder continents(Consumer<ContinentCgBuilder> selection, Consumer<ContinentsArgs> options) {
        return $_field("continents", new ContinentCgBuilder(), selection, new ContinentsArgs(), options);
    }

    public QueryCgBuilder continents(ContinentCgBuilder selection, Consumer<ContinentsArgs> options) {
        return $_field("continents", selection, new ContinentsArgs(), options);
    }

    public QueryCgBuilder countries(Consumer<CountryCgBuilder> selection) {
        return $_field("countries", new CountryCgBuilder(), selection);
    }

    public QueryCgBuilder countries(CountryCgBuilder selection) {
        return $_field("countries", selection);
    }

    public QueryCgBuilder countries(Consumer<CountryCgBuilder> selection, Consumer<CountriesArgs> options) {
        return $_field("countries", new CountryCgBuilder(), selection, new CountriesArgs(), options);
    }

    public QueryCgBuilder countries(CountryCgBuilder selection, Consumer<CountriesArgs> options) {
        return $_field("countries", selection, new CountriesArgs(), options);
    }

    public QueryCgBuilder country(Consumer<CountryCgBuilder> selection) {
        return $_field("country", new CountryCgBuilder(), selection);
    }

    public QueryCgBuilder country(CountryCgBuilder selection) {
        return $_field("country", selection);
    }

    public QueryCgBuilder country(Consumer<CountryCgBuilder> selection, Consumer<CountryArgs> options) {
        return $_field("country", new CountryCgBuilder(), selection, new CountryArgs(), options);
    }

    public QueryCgBuilder country(CountryCgBuilder selection, Consumer<CountryArgs> options) {
        return $_field("country", selection, new CountryArgs(), options);
    }

    public QueryCgBuilder language(Consumer<LanguageCgBuilder> selection) {
        return $_field("language", new LanguageCgBuilder(), selection);
    }

    public QueryCgBuilder language(LanguageCgBuilder selection) {
        return $_field("language", selection);
    }

    public QueryCgBuilder language(Consumer<LanguageCgBuilder> selection, Consumer<LanguageArgs> options) {
        return $_field("language", new LanguageCgBuilder(), selection, new LanguageArgs(), options);
    }

    public QueryCgBuilder language(LanguageCgBuilder selection, Consumer<LanguageArgs> options) {
        return $_field("language", selection, new LanguageArgs(), options);
    }

    public QueryCgBuilder languages(Consumer<LanguageCgBuilder> selection) {
        return $_field("languages", new LanguageCgBuilder(), selection);
    }

    public QueryCgBuilder languages(LanguageCgBuilder selection) {
        return $_field("languages", selection);
    }

    public QueryCgBuilder languages(Consumer<LanguageCgBuilder> selection, Consumer<LanguagesArgs> options) {
        return $_field("languages", new LanguageCgBuilder(), selection, new LanguagesArgs(), options);
    }

    public QueryCgBuilder languages(LanguageCgBuilder selection, Consumer<LanguagesArgs> options) {
        return $_field("languages", selection, new LanguagesArgs(), options);
    }

    /**
     * Arguments of <code>continent</code>. The required ones are always parameters of the method.
     */
    public static class ContinentArgs extends CgFieldBuilder<ContinentArgs> {

        public ContinentArgs $_addAllArgs() {
            $_arg("code");
            return this;
        }

        public ContinentArgs code() {
            return $_arg("code");
        }

        public ContinentArgs code(Consumer<CgArgBuilder> options) {
            return $_arg("code", options);
        }
    }

    /**
     * Arguments of <code>continents</code>. The required ones are always parameters of the method.
     */
    public static class ContinentsArgs extends CgFieldBuilder<ContinentsArgs> {

        public ContinentsArgs $_addAllArgs() {
            $_arg("filter");
            return this;
        }

        public ContinentsArgs filter() {
            return $_arg("filter");
        }

        public ContinentsArgs filter(Consumer<ContinentFilterInputCgBuilder> selection) {
            return $_arg("filter", new ContinentFilterInputCgBuilder(), selection);
        }

        public ContinentsArgs filter(Consumer<ContinentFilterInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("filter", new ContinentFilterInputCgBuilder(), selection, options);
        }
    }

    /**
     * Arguments of <code>countries</code>. The required ones are always parameters of the method.
     */
    public static class CountriesArgs extends CgFieldBuilder<CountriesArgs> {

        public CountriesArgs $_addAllArgs() {
            $_arg("filter");
            return this;
        }

        public CountriesArgs filter() {
            return $_arg("filter");
        }

        public CountriesArgs filter(Consumer<CountryFilterInputCgBuilder> selection) {
            return $_arg("filter", new CountryFilterInputCgBuilder(), selection);
        }

        public CountriesArgs filter(Consumer<CountryFilterInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("filter", new CountryFilterInputCgBuilder(), selection, options);
        }
    }

    /**
     * Arguments of <code>country</code>. The required ones are always parameters of the method.
     */
    public static class CountryArgs extends CgFieldBuilder<CountryArgs> {

        public CountryArgs $_addAllArgs() {
            $_arg("code");
            return this;
        }

        public CountryArgs code() {
            return $_arg("code");
        }

        public CountryArgs code(Consumer<CgArgBuilder> options) {
            return $_arg("code", options);
        }
    }

    /**
     * Arguments of <code>language</code>. The required ones are always parameters of the method.
     */
    public static class LanguageArgs extends CgFieldBuilder<LanguageArgs> {

        public LanguageArgs $_addAllArgs() {
            $_arg("code");
            return this;
        }

        public LanguageArgs code() {
            return $_arg("code");
        }

        public LanguageArgs code(Consumer<CgArgBuilder> options) {
            return $_arg("code", options);
        }
    }

    /**
     * Arguments of <code>languages</code>. The required ones are always parameters of the method.
     */
    public static class LanguagesArgs extends CgFieldBuilder<LanguagesArgs> {

        public LanguagesArgs $_addAllArgs() {
            $_arg("filter");
            return this;
        }

        public LanguagesArgs filter() {
            return $_arg("filter");
        }

        public LanguagesArgs filter(Consumer<LanguageFilterInputCgBuilder> selection) {
            return $_arg("filter", new LanguageFilterInputCgBuilder(), selection);
        }

        public LanguagesArgs filter(Consumer<LanguageFilterInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("filter", new LanguageFilterInputCgBuilder(), selection, options);
        }
    }
}
