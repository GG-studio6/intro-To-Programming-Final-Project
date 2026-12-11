package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;

/**
 * Author: Geewant Khanal
 * Student Id: 2676028
 */
@Getter
@Setter
@EqualsAndHashCode
public class Course {
    private String courseId;
    private String courseName;
    private double credits;
    private Department department;
    private ArrayList<Assignment> assignments;
    private ArrayList<Student> registeredStudents;
    private ArrayList<Integer> finalScores;

    public static int nextId = 1;

    /**
     * This is a constructor with course name, credits, and department
     * the course Id is created automatically and all list start empty
     */
    public Course (String courseName, double credits, Department department) {
        this.courseName = Util.toTitleCase(courseName);
        this.credits = credits;
        this.department = department;
        this.courseId = String.format("C-%s-%02d",department.getDepartmentName(),nextId++);
        this.assignments = new ArrayList<>();
        this.registeredStudents = new ArrayList<>();
        this.finalScores = new ArrayList<>();
    }

    /**
     * This is a helper method that checks if the sum of all the weighted assignments of a
     * course equals to 100%
     * @return True if they equal 100% and false if not.
     */
    public boolean isAssignmentWeightValid() {
        if (assignments == null || assignments.isEmpty()) {
            return false;
        }

        double totalWeight = 0.0;
        for (Assignment assignment : assignments) {
            if (assignment != null) {
                totalWeight += assignment.getWeight();
            }
        }
        return Math.abs(totalWeight - 100.0) < 0.0001 ;
    }

    /**
     * This is a method that adds a student to the course and also
     * a new null element to each assignment and for the final score.
     * @param student
     * @return
     */
    public boolean registerStudent(Student student) {
        if (student == null || registeredStudents.contains(student)) {
            return false;
        }
        registeredStudents.add(student);
        finalScores.add(null);

        for (Assignment assignment : assignments) {
            if (assignment != null) {
                assignment.getScores().add(null);
            }
        }
        if (student.getRegisteredCourses() != null && !student.getRegisteredCourses().contains(this)) {
            student.getRegisteredCourses().add(this);
        }
        return true;
    }

    /**
     * This is a method that calculates the weighted average of a student
     * @return the weighted average of a student
     */
    public int[] calcStudentAverageScore() {
        if (registeredStudents == null || registeredStudents.isEmpty()) {
            return new int[0];
        }

        int[] averages = new int[registeredStudents.size()];

        if (assignments == null || assignments.isEmpty()) {
            return averages; // all 0s
        }

        for (int i = 0; i < registeredStudents.size(); i++) {
            double weightSum = 0.0;

            for (Assignment assignment : assignments) {
                if (assignment == null || assignment.getScores() == null || i >= assignment.getScores().size()) {
                    continue;
                }
                Integer score = assignment.getScores().get(i);
                    if (score != null) {
                        weightSum += score * (assignment.getWeight() / 100.0);
                    }
                }

                averages[i] = (int) Math.round(weightSum);
            }
            return averages;
    }

    /**
     * This is a method that adds a new assignment to a course and initialize
     * a null score slot for every student currently registered in the course
     */
    public boolean addAssignment(String assignmentName, double weight) {
        if (assignmentName == null || assignmentName.isEmpty() ||  weight <= 0) {
            return false;
        }
        if (assignments == null) {
            assignments = new ArrayList<>();
        }
        if (registeredStudents == null) {
            registeredStudents = new ArrayList<>();
        }

        Assignment assignment = new Assignment(assignmentName, weight);

        ArrayList<Integer> initialScore = new ArrayList<>();
        for (int i = 0; i < registeredStudents.size(); i++) {
            initialScore.add(null);
        }
        assignment.setScores(initialScore);
        assignments.add(assignment);
        return true;
    }

    /**
     * This is a method that generates random scores for every assigment
     * in the course and updates the finalScore list with each student's
     * weighted average.
     */
    public void generateScores() {
        if (assignments != null) {
            for (Assignment assignment : assignments) {
                if (assignment != null) {
                    assignment.generateRandomScores();
                }
            }
        }
        int[] averages = calcStudentAverageScore();
        if (finalScores == null) {
            finalScores = new ArrayList<>();
        }
        finalScores.clear();
        for (int average : averages) {
            finalScores.add(average);
        }
    }

    /**
     * This method displays a formatted table of assignment scores,
     * final scores, and assignment averages for all registered student
     */
    public void displayScores() {
        String deptId = (department != null && department.getDepartmentId() != null)
                ? department.getDepartmentId()
                : "N/A";
        System.out.println("Course: " + courseName + " (" + courseId + ") [Dept: " + deptId + "]");

        if (registeredStudents == null || registeredStudents.isEmpty()) {
            System.out.println("No registered students.");
            return;
        }

        int[] averages = calcStudentAverageScore();

        // Header row
        System.out.printf("%-22s", "Student");
        if (assignments != null) {
            for (Assignment a : assignments) {
                if (a != null) {
                    System.out.printf("%16s", a.getAssignmentName());
                }
            }
        }
        System.out.printf("%15s%n", "Final Score");

        // Student rows
        for (int s = 0; s < registeredStudents.size(); s++) {
            Student student = registeredStudents.get(s);
            String name = (student != null) ? student.getStudentName() : "Unknown";
            System.out.printf("%-22s", name);

            if (assignments != null) {
                for (Assignment a : assignments) {
                    Integer score = (a != null && a.getScores() != null && s < a.getScores().size())
                            ? a.getScores().get(s)
                            : null;
                    System.out.printf("%16s", score != null ? score : "-");
                }
            }

                int finalScore = (finalScores != null && s < finalScores.size() && finalScores.get(s) != null)
                        ? finalScores.get(s)
                        : averages[s];
                System.out.printf("%15d%n", finalScore);
            }

            // Assignment averages row
            System.out.printf("%-22s", "Average");
            if (assignments != null) {
                for (Assignment a : assignments) {
                    if (a != null) {
                        System.out.printf("%16.1f", a.calcAssignmentAvg());
                    }
                }
            }
            System.out.println();
        }

    /**
     * This is a method that converts the course into a simplified string
     * with ID, name, credits, and department.
     */
    public String toSimplifiedString() {
            String simplifingString = (department != null)
                    ? department.getDepartmentName() : "N/A";
            return "Course [ID=" + courseId +
                    ", Name=" + courseName +
                    ", Credits=" + credits +
                    ", Department=" + department +"]";
        }

    /**
     * This is a method that converts a course to a string that contains
     * the courseId, the courseName,the credits, the departmentName,
     * the assignments, the registeredStudents(only the studentId, the studentName and the departmentName),
     * and a line to show if the current isAssignmentWeightValid is valid or not.
     */
    @Override
    public String toString() {
        // this part gets the department name
        String deptName;
        if (department != null) {
        deptName = department.getDepartmentName();
        }  else {
            deptName = "N/A";
        }
        // this part starts building the result
        String result = "Course ID:" + courseId + "\n";
        result += ", Name:" + courseName + "\n";
        result += ", Credits:" + credits + "\n";
        result+= "Department:" + deptName + "\n";

        // this adds the assignments
        result += "Assignments:\n";
        for (int i = 0; i < assignments.size(); i++) {
            result += " " + registeredStudents.get(i).toSimplifiedString() + "\n";
        }

        // this adds the student
        result += "Registered Students:\n";
        for (int i = 0; i < registeredStudents.size(); i++) {
            result += " " + registeredStudents.get(i).toSimplifiedString() + "\n";
        }

        // this shows if the weights add up to 100
        if (isAssignmentWeightValid()) {
            result += "Assignment Weights are valid (total is 100%)";
        } else {
            result += "Assignment Weights are invalid (total is not 100%)";
        }

        return result;
    }
}
