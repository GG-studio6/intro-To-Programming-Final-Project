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
        assertTrue(Department.isDepartmentNameValid("Computer Science"));
        assertTrue(Department.isDepartmentNameValid("Math"));
    }
    @Test
    public void testDepartment(){
        Department department = new Department("Computer Science And Math");
        assertEquals("D01", department.getDepartmentId());
        assertEquals("Computer Science And Math", department.getDepartmentName());
    }
}
