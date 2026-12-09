package org.example;

import java.util.ArrayList;

/**
 * Author: Geewant Khanal
 * Student Id: 2676028
 */

public class Course {
    private String courseId;
    private String courseName;
    private double credits;
    private Department department;
    private ArrayList<Assignment> assignments;
    private ArrayList<Student> registeredStudents;

    public static int nextId = 1;

    /**
     * This is a helper method that checks if the sum of all the weighted assignments of a
     * course equals to 100%
     * @return True if they equal 100% and false if not.
     */
    public static boolean isAssignmentWeightValid() {
        if (Assignment == null || assignment.isEmpty()) {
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
}
