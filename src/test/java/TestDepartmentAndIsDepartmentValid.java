import org.example.Department;
import org.junit.jupiter.api.Test;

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
}
