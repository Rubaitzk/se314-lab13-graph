package graph;

import static org.junit.Assert.*;
import java.util.*;
import org.junit.Test;

/** Tests for instance methods of Graph<String>. Run via concrete subclasses. */
public abstract class GraphInstanceTest {

    /*
     * Testing strategy
     *
     * add(v):    graph empty / non-empty; v new / duplicate
     * set(s,t,w): w = 0 / >0; edge new / existing; s,t existing / not existing;
     *             s == t (self loop); returns 0 / previous weight
     * remove(v): v present / absent; v has no edges / has incoming / outgoing edges
     * vertices(): empty / several; returned set is unmodifiable
     * sources(t), targets(s): vertex has 0 / 1 / many edges; vertex absent;
     *             direction matters (A->B is not B->A)
     */

    /** Overridden by each implementation's test class. */
    public abstract Graph<String> emptyInstance();

    @Test(expected = AssertionError.class)
    public void testAssertionsEnabled() {
        assert false;
    }

    // ---------- creating / vertices ----------
    @Test
    public void testInitialVerticesEmpty() {
        assertEquals("expected new graph to have no vertices",
                Collections.emptySet(), emptyInstance().vertices());
    }

    @Test
    public void testAddNewVertex() {
        Graph<String> g = emptyInstance();
        assertTrue(g.add("A"));
        assertEquals(Set.of("A"), g.vertices());
    }

    @Test
    public void testAddDuplicateVertex() {
        Graph<String> g = emptyInstance();
        g.add("A");
        assertFalse(g.add("A"));
        assertEquals(Set.of("A"), g.vertices());
    }

    @Test
    public void testAddMultipleVertices() {
        Graph<String> g = emptyInstance();
        assertTrue(g.add("A"));
        assertTrue(g.add("B"));
        assertTrue(g.add("C"));
        assertEquals(Set.of("A", "B", "C"), g.vertices());
    }

    @Test(expected = UnsupportedOperationException.class)
    public void testVerticesUnmodifiable() {
        Graph<String> g = emptyInstance();
        g.add("A");
        g.vertices().add("HACK");
    }

    // ---------- removing vertices ----------
    @Test
    public void testRemoveExistingVertex() {
        Graph<String> g = emptyInstance();
        g.add("A");
        g.add("B");
        assertTrue(g.remove("A"));
        assertEquals(Set.of("B"), g.vertices());
    }

    @Test
    public void testRemoveMissingVertex() {
        Graph<String> g = emptyInstance();
        g.add("A");
        assertFalse(g.remove("Z"));
        assertEquals(Set.of("A"), g.vertices());
    }

    @Test
    public void testRemoveVertexRemovesIncidentEdges() {
        Graph<String> g = emptyInstance();
        g.set("A", "B", 1);
        g.set("B", "C", 2);
        g.set("C", "B", 3);
        assertTrue(g.remove("B"));
        assertEquals(Set.of("A", "C"), g.vertices());
        assertTrue(g.targets("A").isEmpty());
        assertTrue(g.sources("C").isEmpty());
        assertTrue(g.targets("C").isEmpty());
    }

    // ---------- edges: add / update / delete ----------
    @Test
    public void testSetNewEdgeReturnsZeroAndAddsVertices() {
        Graph<String> g = emptyInstance();
        assertEquals(0, g.set("A", "B", 5));
        assertEquals(Set.of("A", "B"), g.vertices());
        assertEquals(Map.of("B", 5), g.targets("A"));
        assertEquals(Map.of("A", 5), g.sources("B"));
    }

    @Test
    public void testSetUpdateReturnsPreviousWeight() {
        Graph<String> g = emptyInstance();
        g.set("A", "B", 5);
        assertEquals(5, g.set("A", "B", 9));
        assertEquals(Map.of("B", 9), g.targets("A"));
        assertEquals(Map.of("A", 9), g.sources("B"));
    }

    @Test
    public void testSetZeroRemovesEdgeKeepsVertices() {
        Graph<String> g = emptyInstance();
        g.set("A", "B", 5);
        assertEquals(5, g.set("A", "B", 0));
        assertTrue(g.targets("A").isEmpty());
        assertTrue(g.sources("B").isEmpty());
        assertEquals(Set.of("A", "B"), g.vertices());
    }

    @Test
    public void testSetZeroOnMissingEdgeReturnsZero() {
        Graph<String> g = emptyInstance();
        g.add("A");
        g.add("B");
        assertEquals(0, g.set("A", "B", 0));
        assertTrue(g.targets("A").isEmpty());
    }

    @Test
    public void testSelfLoop() {
        Graph<String> g = emptyInstance();
        assertEquals(0, g.set("A", "A", 4));
        assertEquals(Map.of("A", 4), g.targets("A"));
        assertEquals(Map.of("A", 4), g.sources("A"));
        assertEquals(Set.of("A"), g.vertices());
    }

    // ---------- sources / targets ----------
    @Test
    public void testSourcesAndTargetsMultipleEdges() {
        Graph<String> g = emptyInstance();
        g.set("A", "C", 1);
        g.set("B", "C", 2);
        g.set("C", "D", 3);
        g.set("C", "E", 4);
        assertEquals(Map.of("A", 1, "B", 2), g.sources("C"));
        assertEquals(Map.of("D", 3, "E", 4), g.targets("C"));
    }

    @Test
    public void testDirectionMatters() {
        Graph<String> g = emptyInstance();
        g.set("A", "B", 7);
        assertTrue(g.targets("B").isEmpty());
        assertTrue(g.sources("A").isEmpty());
    }

    @Test
    public void testVertexWithNoEdges() {
        Graph<String> g = emptyInstance();
        g.add("A");
        assertTrue(g.sources("A").isEmpty());
        assertTrue(g.targets("A").isEmpty());
    }

    @Test
    public void testUnknownVertexHasNoEdges() {
        Graph<String> g = emptyInstance();
        assertTrue(g.sources("X").isEmpty());
        assertTrue(g.targets("X").isEmpty());
    }
}