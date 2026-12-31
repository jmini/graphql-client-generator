package mapped.api;

import java.util.List;

import org.eclipse.microprofile.graphql.Id;
import org.eclipse.microprofile.graphql.Name;
import org.eclipse.microprofile.graphql.NonNull;
import org.eclipse.microprofile.graphql.Query;

import io.smallrye.graphql.client.typesafe.api.GraphQLClientApi;
import mapped.model.BookFilter;
import mapped.model.Node;
import mapped.model.SearchResult;

@GraphQLClientApi
public interface MappedClientApi {

    @Query("nodes")
    List<Node> nodes(@Name("ids") @NonNull @Id List<@NonNull String> ids);

    @Query("search")
    List<SearchResult> search(@Name("filter") BookFilter filter);
}
