package org.example;

import java.util.ArrayList;

/**
 * Author: Geewant Khanal
 * Student Id: 2676028
 */
public class Assignment {
    private String assignmentId;
    private String assignmentName;
    private double weight;
    private ArrayList<Integer> scores;

    public static int nextId = 1;

    /**
     * This is a method that calculates the average score for the assignment
     * @return Average score of an assignment
     */
    public double calcAssignmentAvg() {
        if (scores == null || scores.isEmpty()) {
            return 0.0;
        }
        int sum = 0;
        int count = 0;
        for (Integer score : scores) {
            if (score != null) {
                sum += score;
                count++;
            }
        }
        return count == 0 ? 0.0 : (double) sum / count;
    }
}
