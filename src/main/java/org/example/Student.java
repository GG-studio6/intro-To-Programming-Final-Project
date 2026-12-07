/**
 * Author: Geewant Khanal
 * Student Id: 2676028
 */


package org.example;

import java.util.ArrayList;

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
}
