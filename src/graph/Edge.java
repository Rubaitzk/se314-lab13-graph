package graph;

/**
 * Immutable weighted directed edge between two String vertices.
 */
public class Edge {

    // Abstraction function:
    //   AF(source, target, weight) = a directed edge source -> target with the given weight
    // Representation invariant:
    //   source != null, target != null, weight >= 0
    // Safety from rep exposure:
    //   all fields are private final; String and int are immutable;
    //   no mutators, so nothing mutable is ever returned or stored from a client.

    private final String source;
    private final String target;
    private final int weight;

    /**
     * @throws IllegalArgumentException if source or target is null, or weight is negative
     */
    public Edge(String source, String target, int weight) {
        if (source == null || target == null || weight < 0) {
            throw new IllegalArgumentException("invalid edge");
        }
        this.source = source;
        this.target = target;
        this.weight = weight;
        checkRep();
    }

    private void checkRep() {
        assert source != null;
        assert target != null;
        assert weight >= 0;
    }

    public String getSource() { return source; }
    public String getTarget() { return target; }
    public int getWeight()    { return weight; }

    @Override
    public String toString() {
        return source + " -> " + target + " (" + weight + ")";
    }
}