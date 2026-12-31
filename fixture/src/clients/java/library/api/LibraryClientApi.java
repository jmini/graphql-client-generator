package library.api;

import java.util.List;

import org.eclipse.microprofile.graphql.Id;
import org.eclipse.microprofile.graphql.Mutation;
import org.eclipse.microprofile.graphql.Name;
import org.eclipse.microprofile.graphql.NonNull;
import org.eclipse.microprofile.graphql.Query;

import io.smallrye.graphql.client.typesafe.api.GraphQLClientApi;
import io.smallrye.graphql.client.typesafe.api.NestedParameter;
import library.model.AddBookInput;
import library.model.AddBookPayload;
import library.model.BookFilter;
import library.model.BookFilter2;
import library.model.ChangeDetailsInput;
import library.model.Library;
import library.model.Library2;
import library.model.Library3;
import library.model.Node;
import library.model.NodeId;
import library.model.RenameBookInput;
import library.model.SearchResult;
import library.model.Shelf;
import library.model.Shelf2;
import library.model.ShelfFilter;
import library.model.UpdateBookInput;
import library.model.UpdateBookInput2;
import library.model.UpdateBookPayload;

@GraphQLClientApi
public interface LibraryClientApi {

    /**
     * Find a node by its ID.
     */
    @Query("node")
    Node node(@Name("id") @NonNull @Id String id);

    @Query("nodes")
    List<NodeId> nodes(@Name("ids") @NonNull @Id List<@NonNull String> ids, @Name("first") Integer first);

    @Query("library")
    Library library(@Name("name") @NonNull String name, @NestedParameter("books") @Name("first") Integer pageSize, @NestedParameter("books") @Name("after") String booksAfter, @NestedParameter("books") @Name("filter") BookFilter booksFilter, @NestedParameter("books.nodes.reviews") @Name("minimum") @NonNull Integer reviewsMinimum, @NestedParameter("books.nodes.reviews") @Name("language") @NonNull String reviewsLanguage, @NestedParameter("books.nodes.frenchReviews") @Name("language") @NonNull String frenchReviewsLanguage);

    @Query("library")
    Library2 libraryWithDates(@Name("name") @NonNull String name, @NestedParameter("books") @Name("filter") BookFilter2 booksFilter);

    @Query("library")
    Library3 libraryWithTitles(@Name("name") @NonNull String name, @NestedParameter("books") @Name("first") @NonNull Integer booksFirst);

    @Query("search")
    List<SearchResult> search(@Name("filter") BookFilter filter, @Name("text") String text);

    /**
     * The shelves of each room
     */
    @Query("shelves")
    List<List<Shelf>> shelves(@Name("positions") @NonNull List<@NonNull List<@NonNull Integer>> positions, @Name("filter") ShelfFilter filter);

    /**
     * The shelves of each room
     */
    @Query("shelves")
    List<List<Shelf2>> shelvesWithTitles(@Name("positions") @NonNull List<@NonNull List<@NonNull Integer>> positions);

    @Mutation("addBook")
    AddBookPayload addBook(@Name("input") @NonNull AddBookInput input);

    @Mutation("updateBook")
    UpdateBookPayload updateBook(@Name("input") @NonNull UpdateBookInput input);

    @Mutation("updateBook")
    UpdateBookPayload renameBook(@Name("input") @NonNull RenameBookInput input);

    @Mutation("updateBook")
    UpdateBookPayload moveBook(@Name("input") @NonNull UpdateBookInput2 change);

    @Mutation("updateBook")
    UpdateBookPayload changeDetails(@Name("input") @NonNull ChangeDetailsInput input);
}
