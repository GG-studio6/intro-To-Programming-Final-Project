/**
 * Author name: Geewant Khanal
 * Student ID: 2676028
 */

package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@ToString
@EqualsAndHashCode
@Getter
@Setter
public class Address {
    private int streetNo;
    private String street;
    private String city;
    private Province province;
    private String postalCode;

    public enum Province {
        AB,BC,MB,NB,NL,NS,ON,PE,QC,SK
    }

    /**
     * this is a helper method that checks if a postal code is valid or
     * not. The postal code must follow the format: "CDCD" where "C"
     * is a character, while "D" is a digit, such as "A1B2C3."
     * @param postalCode original postal code
     * @return is postal code valid
     */
    public static boolean isPostalCodeValid(String postalCode) {

        if (postalCode == null || postalCode.length() != 6) {
         return false;
        }
        for (int i = 0; i < 6; i++) {
            char c = postalCode.charAt(i);

            if (i % 2 == 0) {
                // even indexes (0,2,4) for letters "C"
                if (!Character.isLetter(c)) {
                    return false;
                }
            }
            else  {
                // odd indexes (1,3,5) for letters "D"
                if (!Character.isDigit(c)) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * An all argument Constructor that fist checks if the parameter
     * 'postalCode' is valid or not, if its valid,
     * set all fields with the field of postal code
     * having all its characters in uppercase.
     * If the parameter 'postalCode' is invalid,
     * then set every field to null except for
     * the field 'streetNo,' which will equal to
     * zero.
     */
    public Address(int streetNo, String street, String city, Province province, String postalCode) {
        if (isPostalCodeValid(postalCode)) {
            this.streetNo = streetNo;
            this.street = street;
            this.city = city;
            this.province = province;
            this.postalCode = postalCode.toUpperCase(); // this brings all the characters in the 'postalCode' field to uppercase.
        } else {
            this.streetNo = 0;
            this.street = null;
            this.city = null;
            this.province = null;
            this.postalCode = null;
        }
    }
}
