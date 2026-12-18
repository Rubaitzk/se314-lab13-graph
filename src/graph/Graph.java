package graph;

import java.util.Map;
import java.util.Set;

/**
 * A mutable weighted directed graph with labeled vertices.
 * Vertices are immutable labels (compared with equals). Edge weights are positive ints.
 * @param <L> type of vertex labels (immutable, with correct equals/hashCode)
 */
public interface Graph<L> {

    /** @return a new empty graph */
    public static Graph<String> empty() {
        return new ConcreteEdgesGraph();
    }

    /** Add a vertex. @return true if added, false if already present */
    public boolean add(L vertex);

    /**
     * Add, update, or remove a directed edge. Adds source/target if absent.
     * If weight is nonzero, sets the edge weight; if zero, removes the edge (if any).
     * @return the previous weight of the edge, or 0 if there was none
     */
    public int set(L source, L target, int weight);

    /** Remove a vertex and all edges to/from it. @return true if it was present */
    public boolean remove(L vertex);

    /** @return unmodifiable set of all vertices */
    public Set<L> vertices();

    /** @return map of source vertex -> weight, for edges ending at target */
    public Map<L, Integer> sources(L target);

    /** @return map of target vertex -> weight, for edges starting at source */
    public Map<L, Integer> targets(L source);
}