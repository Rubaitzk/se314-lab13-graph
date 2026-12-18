package graph;

import java.util.*;

/**
 * Mutable weighted directed graph, represented by a set of vertices and a list of edges.
 */
public class ConcreteEdgesGraph implements Graph<String> {

    private final Set<String> vertices = new HashSet<>();
    private final List<Edge> edges = new ArrayList<>();

    // Abstraction function:
    //   AF(vertices, edges) = the weighted directed graph whose vertices are `vertices`
    //   and which has an edge s -> t of weight w for each Edge(s, t, w) in `edges`.
    // Representation invariant:
    //   vertices and edges are non-null; no null vertex; every edge's source and target
    //   are in vertices; every stored edge has weight > 0; no two edges share the same
    //   (source, target) pair.
    // Safety from rep exposure:
    //   fields are private final; vertices() returns an unmodifiable copy;
    //   sources()/targets() return fresh HashMaps; Edge is immutable, and no Edge
    //   objects or collections of them are ever returned.

    public ConcreteEdgesGraph() {
        checkRep();
    }

    private void checkRep() {
        assert vertices != null;
        assert edges != null;
        for (String v : vertices) assert v != null;
        Set<List<String>> pairs = new HashSet<>();
        for (Edge e : edges) {
            assert vertices.contains(e.getSource());
            assert vertices.contains(e.getTarget());
            assert e.getWeight() > 0;
            assert pairs.add(Arrays.asList(e.getSource(), e.getTarget()));
        }
    }

    @Override
    public boolean add(String vertex) {
        boolean added = vertices.add(vertex);
        checkRep();
        return added;
    }

    @Override
    public int set(String source, String target, int weight) {
        vertices.add(source);
        vertices.add(target);
        int previous = 0;
        Iterator<Edge> it = edges.iterator();
        while (it.hasNext()) {
            Edge e = it.next();
            if (e.getSource().equals(source) && e.getTarget().equals(target)) {
                previous = e.getWeight();
                it.remove();
                break;
            }
        }
        if (weight > 0) {
            edges.add(new Edge(source, target, weight));
        }
        checkRep();
        return previous;
    }

    @Override
    public boolean remove(String vertex) {
        if (!vertices.remove(vertex)) {
            return false;
        }
        edges.removeIf(e -> e.getSource().equals(vertex) || e.getTarget().equals(vertex));
        checkRep();
        return true;
    }

    @Override
    public Set<String> vertices() {
        return Collections.unmodifiableSet(new HashSet<>(vertices));
    }

    @Override
    public Map<String, Integer> sources(String target) {
        Map<String, Integer> result = new HashMap<>();
        for (Edge e : edges) {
            if (e.getTarget().equals(target)) {
                result.put(e.getSource(), e.getWeight());
            }
        }
        return result;
    }

    @Override
    public Map<String, Integer> targets(String source) {
        Map<String, Integer> result = new HashMap<>();
        for (Edge e : edges) {
            if (e.getSource().equals(source)) {
                result.put(e.getTarget(), e.getWeight());
            }
        }
        return result;
    }

    @Override
    public String toString() {
        List<String> edgeStrings = new ArrayList<>();
        for (Edge e : edges) edgeStrings.add(e.toString());
        return "Graph{vertices=" + new TreeSet<>(vertices) + ", edges=" + edgeStrings + "}";
    }
}