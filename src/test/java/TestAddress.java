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
    @Test
    public void testAddress2() {
        int streetNO = 143;
        String streetName = "Jasper Ave";
        String city = "Edmonton";
        Address.Province province = Address.Province.AB;
        String postalCode = "t5j3n2x";

        Address address = new Address(streetNO, streetName, city, province, postalCode);
        Assertions.assertEquals(0, address.getStreetNo());
        Assertions.assertEquals(null, address.getStreet());
        Assertions.assertEquals(null, address.getCity());
        Assertions.assertEquals(null, address.getProvince());
        Assertions.assertEquals(null, address.getPostalCode());
    }
    @Test
    public void testAddress3() {
        int streetNO = 143;
        String streetName = "Jasper Ave";
        String city = "Edmonton";
        Address.Province province = Address.Province.AB;
        String postalCode = "t5j3n2";

        Address address = new Address(streetNO, streetName, city, province, postalCode);
        Assertions.assertEquals(streetNO, address.getStreetNo());
        Assertions.assertEquals(streetName, address.getStreet());
        Assertions.assertEquals(city, address.getCity());
        Assertions.assertEquals(province, address.getProvince());
        Assertions.assertEquals("T5J3N2", address.getPostalCode());
    }
    @Test
    public void testAddress4() {
        int streetNO = 143;
        String streetName = "Jasper Ave";
        String city = "Edmonton";
        Address.Province province = Address.Province.AB;
        String postalCode = "5T3J2N";

        Address address = new Address(streetNO, streetName, city, province, postalCode);
        Assertions.assertEquals(0, address.getStreetNo());
        Assertions.assertEquals(null, address.getStreet());
        Assertions.assertEquals(null, address.getCity());
        Assertions.assertEquals(null, address.getProvince());
        Assertions.assertEquals(null, address.getPostalCode());
    }
}
