import org.junit.jupiter.api.Test;
import org.example.Util;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestUtil {
    /**
     * Author: Geewant Khanal
     * Student ID: 2676028
     */

    @Test
    public void testToTitleCase() {
        assertEquals("Yi Wang", Util.toTitleCase("yi wang"));
        assertEquals("Computer Science And Math", Util.toTitleCase("COMPUTER science and math"));
        assertEquals("A", Util.toTitleCase("a"));
    }
}
