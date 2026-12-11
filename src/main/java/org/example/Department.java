/**
 * Author: Geewant Khanal
 * Student Id: 2676028
 */
package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

@ToString
@EqualsAndHashCode
@Getter
public class Department {
    private String departmentId;  // this increases automatically
     private String departmentName;

    public static int nextId = 1;

    /**
     * This is a Constructor. If the departmentName is
     * invalid, it will create the object with everything as
     * null.
     * @param departmentName original name of the department
     * @return If 'departmentName' is invalid, it will
     * create the object with everything as null. If it's valid,
     * it will create the object normally where 'departmentId'
     * increase by 1 and 'departmentName' stays the same.
     */
    public Department(String departmentName) {
        if (isDepartmentNameValid(departmentName)) {
            this.departmentId = String.format("D%02d", nextId++);
            this.departmentName = Util.toTitleCase(departmentName);
        } else  {
            this.departmentId = null;
            this.departmentName = null;
        }
    }

    /**
     * This is a helper method that checks if the department name is
     * valid or not.
     * @param departmentName original name of the department
     * @return true if the name is valid, and false if it isn't.
     */
    public static boolean isDepartmentNameValid(String departmentName) {
        if (departmentName == null || departmentName.trim().isEmpty()) {
            return false;
        }

        for (int i = 0; i < departmentName.length(); i++) {
            char c = departmentName.charAt(i);

            if (!Character.isLetter(c) && c != ' ') {
                return false;
            }
        }
        return true;
    }

    /**
     * this is a setter for the field 'departmentName'
     * @param departmentName
     */
    public void setDepartmentName(String departmentName) {
        if (isDepartmentNameValid(departmentName)) {
            this.departmentName =Util.toTitleCase(departmentName);
        }
        else  {
            this.departmentName = null;
        }
    }
}
