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
       String postalCode = "a1b2c3";
       boolean orignalCode = Address.isPostalCodeValid(postalCode);
       boolean expected = true;
       boolean actual = Address.isPostalCodeValid(postalCode);
       Assertions.assertEquals(expected, actual);
   }
}
