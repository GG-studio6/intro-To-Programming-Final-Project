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
        boolean postalCode = Address.isPostalCodeValid(originalP);
        boolean expectedPostalCode = true;
        boolean actualPostalCode = Address.isPostalCodeValid(originalP);
        Assertions.assertEquals(expectedPostalCode, actualPostalCode);
    }
}
