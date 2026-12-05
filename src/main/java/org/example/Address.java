/**
 * Author name: Geewant Khanal
 * Student ID: 2676028
 */

package org.example;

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
}
