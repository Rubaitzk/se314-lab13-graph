package graph;

import java.util.*;

/**
 * Mutable weighted directed graph, represented by a list of Vertex objects,
 * each of which stores its own outgoing edges.
 */
public class ConcreteVerticesGraph implements Graph<String> {

    private final List<Vertex> vertices = new ArrayList<>();

    // Abstraction function:
    //   AF(vertices) = the graph whose vertex labels are the labels of the Vertex objects
    //   and which has an edge a -> b of weight w iff some Vertex labeled a has target b -> w.
    // Representation invariant:
    //   vertices non-null; labels are unique; every target label of every Vertex is the label
    //   of some Vertex in the list; all stored weights are > 0.
    // Safety from rep exposure:
    //   `vertices` is private final and never returned; vertices() returns an unmodifiable
    //   set of (immutable) String labels; Vertex objects never leave this class;
    //   sources()/targets() return fresh maps.

    public ConcreteVerticesGraph() {
        checkRep();
    }

    private void checkRep() {
        assert vertices != null;
        Set<String> labels = new HashSet<>();
        for (Vertex v : vertices) assert labels.add(v.getLabel());
        for (Vertex v : vertices) {
            for (Map.Entry<String, Integer> en : v.getTargets().entrySet()) {
                assert labels.contains(en.getKey());
                assert en.getValue() > 0;
            }
        }
    }

    private Vertex find(String label) {
        for (Vertex v : vertices) {
            if (v.getLabel().equals(label)) return v;
        }
        return null;
    }

    @Override
    public boolean add(String vertex) {
        if (find(vertex) != null) return false;
        vertices.add(new Vertex(vertex));
        checkRep();
        return true;
    }

    @Override
    public int set(String source, String target, int weight) {
        add(source);
        add(target);
        int previous = find(source).setTarget(target, weight);
        checkRep();
        return previous;
    }

    @Override
    public boolean remove(String vertex) {
        Vertex v = find(vertex);
        if (v == null) return false;
        vertices.remove(v);
        for (Vertex other : vertices) {
            other.setTarget(vertex, 0); // drop incoming edges
        }
        checkRep();
        return true;
    }

    @Override
    public Set<String> vertices() {
        Set<String> labels = new HashSet<>();
        for (Vertex v : vertices) labels.add(v.getLabel());
        return Collections.unmodifiableSet(labels);
    }

    @Override
    public Map<String, Integer> sources(String target) {
        Map<String, Integer> result = new HashMap<>();
        for (Vertex v : vertices) {
            Integer w = v.getTargets().get(target);
            if (w != null) result.put(v.getLabel(), w);
        }
        return result;
    }

    @Override
    public Map<String, Integer> targets(String source) {
        Vertex v = find(source);
        return (v == null) ? new HashMap<>() : v.getTargets();
    }

    @Override
    public String toString() {
        List<String> parts = new ArrayList<>();
        for (Vertex v : vertices) parts.add(v.toString());
        return "Graph{" + String.join("; ", parts) + "}";
    }
}

/**
 * Mutable vertex: a label plus its outgoing edges (target label -> weight).
 * Internal to this package.
 */
class Vertex {

    private final String label;
    private final Map<String, Integer> targets = new HashMap<>();

    // Abstraction function:
    //   AF(label, targets) = a vertex named `label` with an outgoing edge to t of weight w
    //   for each entry t -> w in targets.
    // Representation invariant:
    //   label != null; every key in targets is non-null; every weight > 0.
    // Safety from rep exposure:
    //   label is a private final immutable String; targets is private and getTargets()
    //   returns a defensive copy.

    Vertex(String label) {
        this.label = label;
        checkRep();
    }

    private void checkRep() {
        assert label != null;
        for (Map.Entry<String, Integer> e : targets.entrySet()) {
            assert e.getKey() != null;
            assert e.getValue() > 0;
        }
    }

    String getLabel() { return label; }

    Map<String, Integer> getTargets() { return new HashMap<>(targets); }

    /** Set (weight > 0) or remove (weight == 0) the edge to target. @return previous weight or 0 */
    int setTarget(String target, int weight) {
        Integer previous = (weight == 0) ? targets.remove(target) : targets.put(target, weight);
        checkRep();
        return (previous == null) ? 0 : previous;
    }

    @Override
    public String toString() {
        return label + " -> " + targets;
    }
}