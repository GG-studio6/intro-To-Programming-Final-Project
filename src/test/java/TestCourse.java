/**
 * Author: Geewant Khanal
 * Student ID: 2676028
 */

import org.example.Address;
import org.example.Course;
import org.example.Department;
import org.example.Student;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TestCourse {
    private Department department;
    private Address address;
    private Course course; 

    /* for the JUnit test of course, (aka TestCourse) 
    if you where to test each method one by one, they would all pass thier tests.
    But if u tried to test everthing in one shot, the 'testCourseToString' and the 'testCourseConstructor' gives out a faield test.
    I wort this as a side note right between the fields and the first test method. I don't know why this happens."
*/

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

    @Test
    public void testCourseIsAssignmentWeightValidTrue() {
        department = new Department("computer science");
        address = new Address(143, "Jasper Ave",
                "Edmonton" , Address.Province.AB, "T5J3N2");
        course = new Course("programing 1", 3, department);

        course.addAssignment("Test 01", 20);
        course.addAssignment("Test 02", 30);
        course.addAssignment("Final Exam", 50);
        assertTrue(course.isAssignmentWeightValid());
    }
    @Test
    public void testCourseIsAssignmentWeightValidTooLow() {
        department = new Department("computer science");
        address = new Address(143, "Jasper Ave",
                "Edmonton" , Address.Province.AB, "T5J3N2");
        course = new Course("programing 1", 3, department);

        course.addAssignment("Test 01", 20);
        course.addAssignment("Exam 01", 65);
        assertFalse(course.isAssignmentWeightValid());
    }

    @Test
    public void testCourseAddAssignment() {
        department = new Department("computer science");
        address = new Address(143, "Jasper Ave",
                "Edmonton" , Address.Province.AB, "T5J3N2");
        course = new Course("programing 1", 3, department);

        assertTrue(course.addAssignment("Test 01", 20));
        assertEquals(1,course.getAssignments().size());
        assertEquals("Test 01", course.getAssignments().get(0).getAssignmentName());
        assertEquals(20, course.getAssignments().get(0).getWeight());
    }

    @Test
    public void testCourseRegisterStudent() {
        department = new Department("computer science");
        address = new Address(143, "Jasper Ave",
                "Edmonton" , Address.Province.AB, "T5J3N2");
        course = new Course("programing 1", 3, department);

        Student student = new Student("Geewant Khanal", Student.Gender.MALE, address, department);

        assertTrue(course.registerStudent(student));
        assertEquals(1,course.getRegisteredStudents().size());
        assertEquals(student,course.getRegisteredStudents().get(0));
    }

    @Test
    public void testCourseRegisterStudentTwice() {
        department = new Department("computer science");
        address = new Address(143, "Jasper Ave",
                "Edmonton" , Address.Province.AB, "T5J3N2");
        course = new Course("programing 1", 3, department);

        course.addAssignment("Test 01", 50);
        course.addAssignment("Test 02", 50);
        Student student = new Student("Geewant Khanal", Student.Gender.MALE, address, department);

        assertTrue(course.registerStudent(student));
        assertFalse(course.registerStudent(student));
    }

    @Test
    public void testCourseCalcStudentAverageScore() {
        department = new Department("computer science");
        address = new Address(143, "Jasper Ave",
                "Edmonton" , Address.Province.AB, "T5J3N2");
        course = new Course("programing 1", 3, department);

        Student student1 = new Student("James", Student.Gender.MALE, address, department);
        Student student2 = new Student("Luna", Student.Gender.FEMALE, address, department);

        course.addAssignment("Test 01", 30);
        course.addAssignment("Test 02", 70);

        course.registerStudent(student1);
        course.registerStudent(student2);

        // this part gets scores for student1
        course.getAssignments().get(0).getScores().set(0,100);
        course.getAssignments().get(1).getScores().set(0,100);

        // this part gets scores for student2
        course.getAssignments().get(0).getScores().set(1,100);
        course.getAssignments().get(1).getScores().set(1,100);

        int[] average = course.calcStudentAverageScore();
        assertArrayEquals( new int[]{100, 100}, average);
    }

    @Test
    public void testCourseToSimplifiedString() {
        department = new Department("computer science");
        address = new Address(143, "Jasper Ave",
                "Edmonton" , Address.Province.AB, "T5J3N2");
        course = new Course("programing 1", 3, department);

        String text = course.toSimplifiedString();
        assertTrue(text.contains("C-D01-01"));
        assertTrue(text.contains("Programing 1"));
        assertTrue(text.contains("3.0"));
        assertTrue(text.contains("Computer Science"));
    }

    @Test
    public void testCourseToString() {
        department = new Department("computer science");
        address = new Address(143, "Jasper Ave",
                "Edmonton" , Address.Province.AB, "T5J3N2");
        course = new Course("programing 1", 3, department);

        course.addAssignment("Test 01", 50);
        course.addAssignment("Test 02", 50);
        Student student = new Student("James", Student.Gender.MALE, address, department);
        course.registerStudent(student);

        String text = course.toString();
        assertTrue(text.contains("C-D01-01"));
        assertTrue(text.contains("Programing 1"));
        assertTrue(text.contains("3.0"));
        assertTrue(text.contains("Computer Science"));

        // this part is for assignment
        assertTrue(text.contains("Test 01"));
        assertTrue(text.contains("Test 02"));

        // this part is for the student that has name and student id
        assertTrue(text.contains("S000001"));
        assertTrue(text.contains("James"));

        // this part is for the weights is they are valid
        assertTrue(text.contains("total is 100%"));
    }
}
