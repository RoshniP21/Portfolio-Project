import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Tests for Watchlist1L. These check the basic methods (add, removeAny,
 * contains, size) and the standard methods (newInstance, clear, transferFrom).
 */
public class Watchlist1LTest {

    // ----- constructor -----

    @Test
    public void testNewListIsEmpty() {
        Watchlist w = new Watchlist1L();
        assertEquals(0, w.size());
    }

    // ----- add -----

    @Test
    public void testAddOneTitle() {
        Watchlist w = new Watchlist1L();
        w.add("Inception");
        assertEquals(1, w.size());
        assertTrue(w.contains("Inception"));
    }

    @Test
    public void testAddThreeTitles() {
        Watchlist w = new Watchlist1L();
        w.add("Inception");
        w.add("Parasite");
        w.add("Coco");
        assertEquals(3, w.size());
        assertTrue(w.contains("Inception"));
        assertTrue(w.contains("Parasite"));
        assertTrue(w.contains("Coco"));
    }

    // ----- removeAny -----

    @Test
    public void testRemoveAnyFromOneTitle() {
        Watchlist w = new Watchlist1L();
        w.add("Inception");
        String removed = w.removeAny();
        assertEquals("Inception", removed);
        assertEquals(0, w.size());
        assertFalse(w.contains("Inception"));
    }

    @Test
    public void testRemoveAnyFromTwoTitles() {
        Watchlist w = new Watchlist1L();
        w.add("Inception");
        w.add("Parasite");
        String removed = w.removeAny();
        assertEquals(1, w.size());
        assertFalse(w.contains(removed)); // the removed one is gone
    }

    // ----- contains -----

    @Test
    public void testContainsOnEmptyList() {
        Watchlist w = new Watchlist1L();
        assertFalse(w.contains("Inception"));
    }

    @Test
    public void testContainsYesAndNo() {
        Watchlist w = new Watchlist1L();
        w.add("Inception");
        w.add("Parasite");
        assertTrue(w.contains("Parasite"));
        assertFalse(w.contains("Titanic"));
        // the list should not have changed
        assertEquals(2, w.size());
    }

    // ----- size -----

    @Test
    public void testSizeAfterAddAndRemove() {
        Watchlist w = new Watchlist1L();
        w.add("A");
        w.add("B");
        w.add("C");
        assertEquals(3, w.size());
        w.removeAny();
        assertEquals(2, w.size());
    }

    // ----- newInstance -----

    @Test
    public void testNewInstanceIsEmpty() {
        Watchlist w = new Watchlist1L();
        w.add("Inception");
        Watchlist other = w.newInstance();
        assertEquals(0, other.size());
        assertEquals(1, w.size()); // the first list is not changed
    }

    // ----- clear -----

    @Test
    public void testClearEmptyList() {
        Watchlist w = new Watchlist1L();
        w.clear();
        assertEquals(0, w.size());
    }

    @Test
    public void testClearListWithTitles() {
        Watchlist w = new Watchlist1L();
        w.add("Inception");
        w.add("Parasite");
        w.clear();
        assertEquals(0, w.size());
        assertFalse(w.contains("Inception"));
    }

    // ----- transferFrom -----

    @Test
    public void testTransferFromEmptyList() {
        Watchlist w = new Watchlist1L();
        w.add("Old");
        Watchlist source = new Watchlist1L();
        w.transferFrom(source);
        assertEquals(0, w.size());
        assertEquals(0, source.size());
    }

    @Test
    public void testTransferFromListWithTitles() {
        Watchlist w = new Watchlist1L();
        w.add("Old");
        Watchlist source = new Watchlist1L();
        source.add("Inception");
        source.add("Parasite");
        w.transferFrom(source);
        assertEquals(2, w.size());
        assertTrue(w.contains("Inception"));
        assertTrue(w.contains("Parasite"));
        assertFalse(w.contains("Old")); // old titles are replaced
        assertEquals(0, source.size()); // source is empty now
    }
}
