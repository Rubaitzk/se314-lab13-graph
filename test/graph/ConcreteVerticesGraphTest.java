package graph;

import static org.junit.Assert.*;
import org.junit.Test;

public class ConcreteVerticesGraphTest extends GraphInstanceTest {

    @Override
    public Graph<String> emptyInstance() {
        return new ConcreteVerticesGraph();
    }

    /*
     * Testing strategy for ConcreteVerticesGraph.toString()
     *   empty graph / vertices with no edges / vertices with edges
     * Testing strategy for Vertex
     *   getLabel; setTarget new/update/zero; getTargets copy; toString
     */

    @Test
    public void testToStringEmpty() {
        assertEquals("Graph{}", new ConcreteVerticesGraph().toString());
    }

    @Test
    public void testToStringWithEdges() {
        ConcreteVerticesGraph g = new ConcreteVerticesGraph();
        g.set("A", "B", 3);
        assertEquals("Graph{A -> {B=3}; B -> {}}", g.toString());
    }

    // ---- Vertex tests ----
    @Test
    public void testVertexLabel() {
        assertEquals("A", new Vertex("A").getLabel());
    }

    @Test
    public void testVertexSetTarget() {
        Vertex v = new Vertex("A");
        assertEquals(0, v.setTarget("B", 5));
        assertEquals(5, v.setTarget("B", 8));
        assertEquals(8, (int) v.getTargets().get("B"));
        assertEquals(8, v.setTarget("B", 0));
        assertTrue(v.getTargets().isEmpty());
    }

    @Test
    public void testVertexTargetsIsCopy() {
        Vertex v = new Vertex("A");
        v.setTarget("B", 2);
        v.getTargets().put("HACK", 9);
        assertEquals(1, v.getTargets().size());
    }

    @Test
    public void testVertexToString() {
        Vertex v = new Vertex("A");
        v.setTarget("B", 2);
        assertEquals("A -> {B=2}", v.toString());
    }
}