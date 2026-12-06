/**
 * Author: Geewant Khanal
 * Student Id: 2676028
 */
package org.example;

public class Department {
    private String departmentId;  // this increases automatically
    private String departmentName;

    public static int nextId = 0;

    public Department(String departmentName) {
        this.departmentId = departmentName.formatted("02%", nextId++);
    }

    /**
     * This is a helper method that checks if the department name is
     * valid or not.
     * @param departmentName original name of the department
     * @return true if the name is valid, and false if it isn't.
     */
    public static boolean isDepartmentNameValid(String departmentName) {
        
    }
}
