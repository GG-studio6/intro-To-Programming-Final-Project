import org.example.Department;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Author: Geewant Khanal
 * Student Id: 2676028
 */

public class TestDepartmentAndIsDepartmentValid {
    @Test
    public void testIsDepartmentValid(){
        assertTrue(Department.isDepartmentNameValid("ComputerScience"));
        assertTrue(Department.isDepartmentNameValid("Math"));
    }
    @Test
    public void testDepartment(){
        Department department = new Department("ComputerScienceAndMath");
        assertEquals("D01", department.getDepartmentId());
        assertEquals("ComputerScienceAndMath", department.getDepartmentName());
    }
}
