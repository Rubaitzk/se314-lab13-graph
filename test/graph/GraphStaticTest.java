package graph;

import static org.junit.Assert.*;
import java.util.Collections;
import org.junit.Test;

/** Tests for the static method Graph.empty(). */
public class GraphStaticTest {
    /*
     * Testing strategy for Graph.empty():
     *   no inputs; only output partition: the result has no vertices.
     */
    @Test(expected = AssertionError.class)
    public void testAssertionsEnabled() {
        assert false; // make sure assertions are enabled with VM argument: -ea
    }

    @Test
    public void testEmptyVerticesEmpty() {
        assertEquals("expected empty() graph to have no vertices",
                Collections.emptySet(), Graph.empty().vertices());
    }
}