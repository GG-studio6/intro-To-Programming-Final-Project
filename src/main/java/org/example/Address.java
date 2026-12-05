package org.example;

public class Address {
    private int streetNo;
    private String street;
    private String city;
    private Province province;
    private String postalCode;

    public enum Province {
        ALBERTA,BRITISHCOLUMBIA,MANITOBA,NEWBRUNSWICK,
        NEWFOUNDLANDANDLANBRADOR,NOVASCOTIA,
        ONTARIO,PRINCEEDWARDISLAND,
        QUEBEC,
        SASKATCHEWAN
    }
}
