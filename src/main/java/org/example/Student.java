/**
 * Author: Geewant Khanal
 * Student Id: 2676028
 */

package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;

@Getter
@EqualsAndHashCode
@Setter
public class Student {
    private String studentId; // 6-digit, starts with a character and should increase automatically
    private String studentName;
    private Gender gender;
    private Address address;
    private Department department;
    private ArrayList<Course> registeredCourses;

    public static int nextId = 1;

    public enum Gender {
        MALE, FEMALE
    }

    /**
     * This is a method that registers a student for a course. When student
     * register, 'null' will aper for the scores of each assignment of the
     * Course.If the course is already registered
     * (exists in the student's registeredCourses list),
     * directly returns false without adding anything.
     * @param course course student wants to register
     * @return show that student is registered for Course.
     */
    public boolean registerCourse (Course course) {
        if (course == null || registeredCourses.contains(course) ) { // This checks if the course is already registered.
         return false;
     }
        // this added the course to student's registered courses list.
        registeredCourses.add(course);

        // this adds the student to the course's registered course list.
        course.registerStudent(this);
        return true;
    }

    /**
     * This is a method that removes the course from the Student's registeredCourses list
     * registeredStudent list. list. If the course is not registered yet
     * (not in the student's registeredCourses list), directly returns false without removing anything.
     * @param course original course student want to drop
     * @return show that student dropped the course
     */
    public boolean dropCourse(Course course) {
        if (course == null || !registeredCourses.contains(course) ) {
            return false;
        }
        registeredCourses.remove(course);

        int index = course.getRegisteredStudents().indexOf(this);
        if (index >= 0) {
            course.getRegisteredStudents().remove(index);
            course.getFinalScores().remove(index);
            for (int i = 0; i < course.getAssignments().size(); i++) {
                course.getAssignments().get(i).getScores().remove(index);
            }
        }
        return true;
    }

    /**
     * This is a Constructor with studentName, gender, address, and department.
     */
    public Student(String studentName, Gender gender, Address address, Department department) {
        setStudentName(studentName);
        this.studentId = String.format("S%06", nextId++);
        this.gender = gender;
        this.address = address;
        this.department = department;
        this.registeredCourses = new ArrayList<>();
    }


     // this is a custom setter for studentName
    public void setStudentName (String studentName) {
        if (studentName != null && !studentName.trim().isEmpty()) {
            this.studentName = Util.toTitleCase(studentName);
        } else  {
            this.studentName = null;
        }
    }

    /**
     * this converts student to a simple string with their Id, name, and department name.
     * @return
     */
    public String toSimplifiedString() {
        String deptName = (department != null) ? department.getDepartmentName() : "N/A";
        return "Student Id " + studentId + ", Name " + studentName + ", Department " + deptName;
    }

    @Override
    /**
     * Detailed toString
     */
    public String toString() {
        String deptName = (department != null) ? department.getDepartmentName() : "N/A";

        String result = "Student [Id " + studentId + ", Name=" + studentName +
                ", Gender=" + gender + ", Address=" + address + ", Department=" + deptName + "]" +
                ", registeredCourses=[";

        if (registeredCourses != null && !registeredCourses.isEmpty()) {
            for (int i=0; i<registeredCourses.size(); i++) {
                Course c = registeredCourses.get(i);
                String courseDept = (c.getDepartment() != null) ? c.getDepartment().getDepartmentName() : "N/A";

                result += "{CourseId=" + c.getCourseId() +
                        ", CourseName=" + c.getCourseName() +
                        ", DepartmentName=" + courseDept + "}";

                if (i < registeredCourses.size() - 1) {
                    result += ", ";
                }
            }
        }
        result += "]";
        return result;
    }
}
