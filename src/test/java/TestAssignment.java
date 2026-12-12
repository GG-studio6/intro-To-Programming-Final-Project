/**
 * Author: Geewant Khanal
 * Student Id: 2676028
 */
import org.example.Address;
import org.example.Assignment;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TestAssignment {

    @Test
    public void testAssignmentConstructor() {
        Assignment assignment = new Assignment("Exam01", 40);
       assertEquals("A01", assignment.getAssignmentId());
       assertEquals("Exam01", assignment.getAssignmentName());
       assertEquals(40.0,assignment.getWeight());
       assertTrue(assignment.getScores().isEmpty());

    }

    @Test
    public void testAssignmentIdIncrease() {
        Assignment a1 = new Assignment("Exam01", 40);
        Assignment a2 = new Assignment("Exam02", 50);

        assertEquals("A01", a1.getAssignmentId());
        assertEquals("A02", a2.getAssignmentId());
    }

    @Test
    public void testCalcAssignmentAvg() {
        Assignment a1 = new Assignment("Exam01", 100);
        a1.getScores().add(80);
        a1.getScores().add(90);
        a1.getScores().add(70);
        assertEquals(80.0,a1.calcAssignmentAvg());
    }
    @Test
    public void testCalcAssignmentAvgIgnoreNull() {
        Assignment a1 = new Assignment("Exam01", 100);
        a1.getScores().add(80);
        a1.getScores().add(90);
        a1.getScores().add(70);
        a1.getScores().add(null);
        assertEquals(80.0,a1.calcAssignmentAvg());
    }
    @Test
    public void testCalcAssignmentAvgNoScore() {
        Assignment a1 = new Assignment("Exam01", 100);
        assertEquals(0.0, a1.calcAssignmentAvg());
    }
}
