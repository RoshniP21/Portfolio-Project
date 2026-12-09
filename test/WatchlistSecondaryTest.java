import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Tests for the extra methods in WatchlistSecondary: isEmpty, merge, toString,
 * and equals. We use Watchlist1L to make the lists.
 */
public class WatchlistSecondaryTest {

    // ----- isEmpty -----

    @Test
    public void testIsEmptyTrue() {
        Watchlist w = new Watchlist1L();
        assertTrue(w.isEmpty());
    }

    @Test
    public void testIsEmptyFalse() {
        Watchlist w = new Watchlist1L();
        w.add("Inception");
        assertFalse(w.isEmpty());
        assertEquals(1, w.size()); // the list should not have changed
    }

    // ----- merge -----

    @Test
    public void testMergeTwoEmptyLists() {
        Watchlist w = new Watchlist1L();
        Watchlist other = new Watchlist1L();
        w.merge(other);
        assertEquals(0, w.size());
        assertEquals(0, other.size());
    }

    @Test
    public void testMergeIntoEmptyList() {
        Watchlist w = new Watchlist1L();
        Watchlist other = new Watchlist1L();
        other.add("Coco");
        other.add("Up");
        w.merge(other);
        assertEquals(2, w.size());
        assertTrue(w.contains("Coco"));
        assertTrue(w.contains("Up"));
        assertEquals(0, other.size());
    }

    @Test
    public void testMergeWithEmptyOther() {
        Watchlist w = new Watchlist1L();
        w.add("Inception");
        Watchlist other = new Watchlist1L();
        w.merge(other);
        assertEquals(1, w.size());
        assertTrue(w.contains("Inception"));
        assertEquals(0, other.size());
    }

    @Test
    public void testMergeNoRepeats() {
        Watchlist w = new Watchlist1L();
        w.add("Inception");
        w.add("Parasite");
        Watchlist other = new Watchlist1L();
        other.add("Coco");
        other.add("Up");
        w.merge(other);
        assertEquals(4, w.size());
        assertTrue(w.contains("Inception"));
        assertTrue(w.contains("Parasite"));
        assertTrue(w.contains("Coco"));
        assertTrue(w.contains("Up"));
        assertEquals(0, other.size());
    }

    @Test
    public void testMergeWithOneRepeat() {
        Watchlist w = new Watchlist1L();
        w.add("Inception");
        w.add("Parasite");
        Watchlist other = new Watchlist1L();
        other.add("Parasite");
        other.add("Coco");
        w.merge(other);
        assertEquals(3, w.size()); // Parasite only counts once
        assertTrue(w.contains("Inception"));
        assertTrue(w.contains("Parasite"));
        assertTrue(w.contains("Coco"));
        assertEquals(0, other.size());
    }

    // ----- toString -----

    @Test
    public void testToStringEmpty() {
        Watchlist w = new Watchlist1L();
        assertEquals("{}", w.toString());
    }

    @Test
    public void testToStringOneTitle() {
        Watchlist w = new Watchlist1L();
        w.add("Inception");
        assertEquals("{Inception}", w.toString());
        assertEquals(1, w.size()); // the title was put back
    }

    @Test
    public void testToStringTwoTitles() {
        Watchlist w = new Watchlist1L();
        w.add("Inception");
        w.add("Parasite");
        String text = w.toString();
        // the order can be either way
        assertTrue(text.equals("{Inception, Parasite}")
                || text.equals("{Parasite, Inception}"));
        assertEquals(2, w.size());
        assertTrue(w.contains("Inception"));
        assertTrue(w.contains("Parasite"));
    }

    // ----- equals -----

    @Test
    public void testEqualsSameList() {
        Watchlist w = new Watchlist1L();
        w.add("Inception");
        assertTrue(w.equals(w));
    }

    @Test
    public void testEqualsTwoEmptyLists() {
        Watchlist a = new Watchlist1L();
        Watchlist b = new Watchlist1L();
        assertTrue(a.equals(b));
    }

    @Test
    public void testEqualsSameTitlesDifferentOrder() {
        Watchlist a = new Watchlist1L();
        a.add("Inception");
        a.add("Parasite");
        Watchlist b = new Watchlist1L();
        b.add("Parasite");
        b.add("Inception");
        assertTrue(a.equals(b));
        // neither list should have changed
        assertEquals(2, a.size());
        assertEquals(2, b.size());
    }

    @Test
    public void testNotEqualDifferentSizes() {
        Watchlist a = new Watchlist1L();
        a.add("Inception");
        Watchlist b = new Watchlist1L();
        b.add("Inception");
        b.add("Parasite");
        assertFalse(a.equals(b));
        assertFalse(b.equals(a));
    }

    @Test
    public void testNotEqualDifferentTitles() {
        Watchlist a = new Watchlist1L();
        a.add("Inception");
        a.add("Parasite");
        Watchlist b = new Watchlist1L();
        b.add("Inception");
        b.add("Coco");
        assertFalse(a.equals(b));
        assertFalse(b.equals(a));
        // neither list should have changed
        assertEquals(2, a.size());
        assertEquals(2, b.size());
    }

    @Test
    public void testNotEqualToNull() {
        Watchlist w = new Watchlist1L();
        assertFalse(w.equals(null));
    }

    @Test
    public void testNotEqualToString() {
        Watchlist w = new Watchlist1L();
        w.add("Inception");
        assertFalse(w.equals("Inception"));
    }
}
