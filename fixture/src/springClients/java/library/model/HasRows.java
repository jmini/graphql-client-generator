package library.model;

import java.util.List;

public interface HasRows {

    List<? extends List<? extends TitledBook>> getRows();
}
