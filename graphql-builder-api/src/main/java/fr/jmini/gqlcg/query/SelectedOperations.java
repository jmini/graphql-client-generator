package fr.jmini.gqlcg.query;

/**
 * The operations of a client: each field of the two root types is one operation.
 *
 * @param query
 *            selected queries, or <code>null</code>
 * @param mutation
 *            selected mutations, or <code>null</code>
 */
public record SelectedOperations(SelectedType query, SelectedType mutation) {
}
