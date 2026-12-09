package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.Random;

/**
 * Author: Geewant Khanal
 * Student Id: 2676028
 */
@Getter
@Setter
@EqualsAndHashCode
public class Assignment {
    private String assignmentId;
    private String assignmentName;
    private double weight;
    private ArrayList<Integer> scores;

    public static int nextId = 1;

    public Assignment(String assignmentName, double weight) {
        this.assignmentId = String.format("A%02d", nextId++); // this increases assignmentId automatically
        setAssignmentName(assignmentName);
        this.weight = weight;
        this.scores = new ArrayList<>();
    }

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

    /**
     * This generates random scores for all students
     * in an assignment
     */
    public void generateRandomScores() {
        if (scores == null || scores.isEmpty()) {
            return;
        }
        Random random = new Random();

        for (int i = 0; i <= scores.size(); i++) {
            int randomNum = random.nextInt(11); //[0,10]
            int score;

            if (randomNum == 0) {
                score = random.nextInt(60); // [0,60)
            } else if (randomNum <= 2) {
                score = 60 + random.nextInt(10); // [60,70)
            } else if (randomNum <= 4) {
                score = 70 + random.nextInt(10); // [70,80)
            } else if (randomNum <= 8) {
                score = 80 + random.nextInt(10); // [80,90)
            } else {
                score = 90 + random.nextInt(11); // [90,100]
            }
            scores.set(i, score);
        }
    }

    @Override
    public String toString() {
        return "Assignment [ID=" + assignmentId +
                ", name=" + assignmentName +
                ", weight=" + weight +"]";
    }
}
