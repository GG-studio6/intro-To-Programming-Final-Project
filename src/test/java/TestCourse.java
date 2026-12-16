/**
 * Author: Geewant Khanal
 * Student ID: 2676028
 */

import org.example.Address;
import org.example.Course;
import org.example.Department;
import org.example.Student;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TestCourse {
    private Department department;
    private Address address;
    private Course course;

    @Test
    public void testCourseConstructor() {
        department = new Department("computer science");
        address = new Address(143, "Jasper Ave",
                "Edmonton" , Address.Province.AB, "T5J3N2");
        course = new Course("programing 1", 3, department);

        assertEquals("C-D01-01", course.getCourseId());
        assertEquals("Programing 1", course.getCourseName());
        assertEquals(department, course.getDepartment());
        assertEquals(3, course.getCredits());
        assertTrue(course.getAssignments().isEmpty());
    }

}
