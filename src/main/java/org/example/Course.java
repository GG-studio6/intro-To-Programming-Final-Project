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
}
