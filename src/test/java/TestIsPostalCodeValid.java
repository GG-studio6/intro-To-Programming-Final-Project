import com.sun.tools.javac.Main;
import org.example.Address;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * Author: Geewant Khanal
 * Student ID: 2676028
 */

public class TestIsPostalCodeValid {
    @Test
    public void testIsPostalCodeValid1() {
        String originalP = "a1b2b3";
        boolean expectedPostalCode = true;
        boolean actualPostalCode = Address.isPostalCodeValid(originalP);
        Assertions.assertEquals(expectedPostalCode, actualPostalCode);
    }

    @Test
    public void testIsPostalCodeValid2() {
        String originalP = "a1b2b3c4";
        boolean expectedPostalCode = false;
        boolean actualPostalCode = Address.isPostalCodeValid(originalP);
        Assertions.assertEquals(expectedPostalCode, actualPostalCode);
    }

    @Test
    public void testIsPostalCodeValid3() {
        String originalP = " ";
        boolean expectedPostalCode = false;
        boolean actualPostalCode = Address.isPostalCodeValid(originalP);
        Assertions.assertEquals(expectedPostalCode, actualPostalCode);
    }

    @Test
    public void testIsPostalCodeValid4() {
        String originalP = "1a2b3c";
        boolean expectedPostalCode = false;
        boolean actualPostalCode = Address.isPostalCodeValid(originalP);
        Assertions.assertEquals(expectedPostalCode, actualPostalCode);
    }

    @Test
    public void testIsPostalCodeValid5() {
        String originalP = "H4L3X9";
        boolean expectedPostalCode = true;
        boolean actualPostalCode = Address.isPostalCodeValid(originalP);
        Assertions.assertEquals(expectedPostalCode, actualPostalCode);
    }
    @Test
    public void testIsPostalCodeValid6() {
        String originalP = "A1B2C";
        boolean expectedPostalCode = false;
        boolean actualPostalCode = Address.isPostalCodeValid(originalP);
        Assertions.assertEquals(expectedPostalCode, actualPostalCode);
    }
    @Test
    public void testIsPostalCodeValid7() {
        String originalP = "H4L 3X9";
        boolean expectedPostalCode = false;
        boolean actualPostalCode = Address.isPostalCodeValid(originalP);
        Assertions.assertEquals(expectedPostalCode, actualPostalCode);
    }
}
