package library.model;

import java.util.List;

public interface Books {

    List<? extends TitledBook> getNodes();
}
