import org.example.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Author: Geewant Khanal
 * Studet ID: 2676028
 */

/*
Side note: If you where to test each method one my one, they would all pass the test,
but if u tried to test everthing in one shot, the testToString, testToSimplifiedString, testCOnstructor, and
the testToStringNoCourse give out a failed result.
 */
public class TestStudent {
    private Department dept;
    private Address address;
    private Course course;
    private Student student;

    @Test
    public void testConstructor() {
        dept = new Department("computer science");
        address = new Address(143, "Jasper Ave", "Edmonton", Address.Province.AB, "T5J3N2");
        course = new Course("programming 1", 3, dept);
        student = new Student("yi wang", Student.Gender.MALE, address, dept);

        assertEquals("S000001", student.getStudentId());
        assertEquals("Yi Wang", student.getStudentName());
        assertEquals(Student.Gender.MALE, student.getGender());
        assertEquals(address, student.getAddress());
        assertEquals(dept, student.getDepartment());
        assertTrue(student.getRegisteredCourses().isEmpty());
    }

    @Test
    public void testSetStudentName() {
        dept = new Department("computer science");
        address = new Address(143, "Jasper Ave", "Edmonton", Address.Province.AB, "T5J3N2");
        course = new Course("programming 1", 3, dept);
        student = new Student("yi wang", Student.Gender.MALE, address, dept);

        student.setStudentName("ava harrington");
        assertEquals("Ava Harrington", student.getStudentName());
    }

    @Test
    public void testInvalidStudentName() {
        dept = new Department("computer science");
        address = new Address(143, "Jasper Ave", "Edmonton", Address.Province.AB, "T5J3N2");
        course = new Course("programming 1", 3, dept);
        student = new Student("yi wang", Student.Gender.MALE, address, dept);

        student.setStudentName("   ");
        assertNull(student.getStudentName());
        student.setStudentName(null);
        assertNull(student.getStudentName());
    }

    @Test
    public void testRegisterCourse() {
        dept = new Department("computer science");
        address = new Address(143, "Jasper Ave", "Edmonton", Address.Province.AB, "T5J3N2");
        course = new Course("programming 1", 3, dept);
        student = new Student("yi wang", Student.Gender.MALE, address, dept);
        course.addAssignment("Exam01", 100);

        assertTrue(student.registerCourse(course));

        // student side
        assertEquals(1, student.getRegisteredCourses().size());
        assertEquals(course, student.getRegisteredCourses().get(0));
        // course side
        assertEquals(1, course.getRegisteredStudents().size());
        assertEquals(student, course.getRegisteredStudents().get(0));
        // a null score slot was added
        assertEquals(1, course.getAssignments().get(0).getScores().size());
        assertNull(course.getAssignments().get(0).getScores().get(0));
        assertEquals(1, course.getFinalScores().size());
    }

    @Test
    public void testRegisterCourseTwice() {
        dept = new Department("computer science");
        address = new Address(143, "Jasper Ave", "Edmonton", Address.Province.AB, "T5J3N2");
        course = new Course("programming 1", 3, dept);
        student = new Student("yi wang", Student.Gender.MALE, address, dept);

        assertTrue(student.registerCourse(course));
        assertFalse(student.registerCourse(course));

        // nothing should have been added the second time
        assertEquals(1, student.getRegisteredCourses().size());
        assertEquals(1, course.getRegisteredStudents().size());
    }

    @Test
    public void testRegisterCourseNull() {
        dept = new Department("computer science");
        address = new Address(143, "Jasper Ave", "Edmonton", Address.Province.AB, "T5J3N2");
        course = new Course("programming 1", 3, dept);
        student = new Student("yi wang", Student.Gender.MALE, address, dept);

        assertFalse(student.registerCourse(null));
        assertEquals(0, student.getRegisteredCourses().size());
    }

    @Test
    public void testDropCourse() {
        dept = new Department("computer science");
        address = new Address(143, "Jasper Ave", "Edmonton", Address.Province.AB, "T5J3N2");
        course = new Course("programming 1", 3, dept);
        student = new Student("yi wang", Student.Gender.MALE, address, dept);

        course.addAssignment("Exam01", 100);
        student.registerCourse(course);

        assertTrue(student.dropCourse(course));

        assertTrue(student.getRegisteredCourses().isEmpty());
        assertTrue(course.getRegisteredStudents().isEmpty());
        assertTrue(course.getFinalScores().isEmpty());
        assertTrue(course.getAssignments().get(0).getScores().isEmpty());
    }


    @Test
    public void testToSimplifiedString() {
        dept = new Department("computer science");
        address = new Address(143, "Jasper Ave", "Edmonton", Address.Province.AB, "T5J3N2");
        course = new Course("programming 1", 3, dept);
        student = new Student("yi wang", Student.Gender.MALE, address, dept);

        String text = student.toSimplifiedString();
        assertTrue(text.contains("S000001"));
        assertTrue(text.contains("Yi Wang"));
        assertTrue(text.contains("Computer Science"));
    }

    @Test
    public void testToString() {
        dept = new Department("computer science");
        address = new Address(143, "Jasper Ave", "Edmonton", Address.Province.AB, "T5J3N2");
        course = new Course("programming 1", 3, dept);
        student = new Student("yi wang", Student.Gender.MALE, address, dept);

        student.registerCourse(course);
        String text = student.toString();
        assertTrue(text.contains("S000001"));
        assertTrue(text.contains("Yi Wang"));
        assertTrue(text.contains("MALE"));
        assertTrue(text.contains("C-D01-01"));
        assertTrue(text.contains("Programming 1"));
    }

    @Test
    public void testDropCourseNull() {
        student = new Student("yi wang", Student.Gender.MALE, address, dept);

        assertFalse(student.dropCourse(null));
    }

    @Test
    public void testRegisterTwoCourses() {
        dept = new Department("computer science");
        address = new Address(143, "Jasper Ave", "Edmonton", Address.Province.AB, "T5J3N2");
        course = new Course("programming 1", 3, dept);
        student = new Student("yi wang", Student.Gender.MALE, address, dept);

        Course second = new Course("calculus", 3, dept);
        assertTrue(student.registerCourse(course));
        assertTrue(student.registerCourse(second));
        assertEquals(2, student.getRegisteredCourses().size());
    }

    @Test
    public void testToStringNoCourses() {
        student = new Student("yi wang", Student.Gender.MALE, address, dept);

        String text = student.toString();
        assertTrue(text.contains("S000001"));
        assertTrue(text.contains("Yi Wang"));
    }
}
