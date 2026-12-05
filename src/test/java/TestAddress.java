import org.example.Address;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * Author: Geewant Khanal
 * Student Id: 2676028
 */

public class TestAddress {
    @Test
    public void testAddress1() {
        int streetNO = 143;
        String streetName = "Jasper Ave";
        String city = "Edmonton";
        Address.Province province = Address.Province.AB;
        String postalCode = "T5J3N2";

        Address address = new Address(streetNO, streetName, city, province, postalCode);
        Assertions.assertEquals(streetNO, address.getStreetNo());
        Assertions.assertEquals(streetName, address.getStreet());
        Assertions.assertEquals(city, address.getCity());
        Assertions.assertEquals(province, address.getProvince());
        Assertions.assertEquals(postalCode, address.getPostalCode());
    }
}
