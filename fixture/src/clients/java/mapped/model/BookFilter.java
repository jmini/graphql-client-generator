package mapped.model;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Objects;

import org.eclipse.microprofile.graphql.Input;
import org.eclipse.microprofile.graphql.Name;

@Input("BookFilter")
public class BookFilter {

    @Name("default")
    private Boolean _default;

    @Name("class")
    private BookClass _class;

    private OffsetDateTime since;

    private List<BookFilter> or;

    public Boolean get_default() {
        return this._default;
    }

    public BookFilter set_default(Boolean _default) {
        this._default = _default;
        return this;
    }

    public BookClass get_class() {
        return this._class;
    }

    public BookFilter set_class(BookClass _class) {
        this._class = _class;
        return this;
    }

    public OffsetDateTime getSince() {
        return this.since;
    }

    public BookFilter setSince(OffsetDateTime since) {
        this.since = since;
        return this;
    }

    public List<BookFilter> getOr() {
        return this.or;
    }

    public BookFilter setOr(List<BookFilter> or) {
        this.or = or;
        return this;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this._default, this._class, this.since, this.or);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BookFilter other = (BookFilter) obj;
        return Objects.equals(this._default, other._default)
                && Objects.equals(this._class, other._class)
                && Objects.equals(this.since, other.since)
                && Objects.equals(this.or, other.or);
    }

    @Override
    public String toString() {
        return "BookFilter [_default=" + this._default + ", _class=" + this._class + ", since=" + this.since + ", or=" + this.or + "]";
    }
}
