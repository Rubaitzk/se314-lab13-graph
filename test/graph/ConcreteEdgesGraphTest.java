package graph;

import static org.junit.Assert.*;
import org.junit.Test;

public class ConcreteEdgesGraphTest extends GraphInstanceTest {

    @Override
    public Graph<String> emptyInstance() {
        return new ConcreteEdgesGraph();
    }

    /*
     * Testing strategy for ConcreteEdgesGraph.toString()
     *   graph empty / has isolated vertices / has edges
     * Testing strategy for Edge
     *   valid construction; getters; toString; null source/target; negative weight; weight 0
     */

    @Test
    public void testToStringEmpty() {
        assertEquals("Graph{vertices=[], edges=[]}", new ConcreteEdgesGraph().toString());
    }

    @Test
    public void testToStringWithEdges() {
        ConcreteEdgesGraph g = new ConcreteEdgesGraph();
        g.set("A", "B", 3);
        g.add("C");
        assertEquals("Graph{vertices=[A, B, C], edges=[A -> B (3)]}", g.toString());
    }

    // ---- Edge tests ----
    @Test
    public void testEdgeGetters() {
        Edge e = new Edge("A", "B", 4);
        assertEquals("A", e.getSource());
        assertEquals("B", e.getTarget());
        assertEquals(4, e.getWeight());
    }

    @Test
    public void testEdgeToString() {
        assertEquals("A -> B (4)", new Edge("A", "B", 4).toString());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testEdgeNullSource() { new Edge(null, "B", 1); }

    @Test(expected = IllegalArgumentException.class)
    public void testEdgeNullTarget() { new Edge("A", null, 1); }

    @Test(expected = IllegalArgumentException.class)
    public void testEdgeNegativeWeight() { new Edge("A", "B", -1); }
}