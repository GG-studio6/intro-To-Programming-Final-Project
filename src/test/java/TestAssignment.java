/**
 * Author: Geewant Khanal
 * Student Id: 2676028
 */
import org.example.Address;
import org.example.Assignment;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TestAssignment {

    /*
    * Side note: if u where to test all the methods in one go, the testAssignmentConstructor,
    *  the testAssignmentToString, and the testAssignmentIdIncrease will give out a
    * failed test. But if u test each method one by one it  says that every method is right. I don't
    * know why this happens.
    * */

    @Test
    public void testAssignmentConstructor() {
        Assignment assignment = new Assignment("Exam01", 40);
       assertEquals("A01", assignment.getAssignmentId());
       assertEquals("Exam01", assignment.getAssignmentName());
       assertEquals(40,assignment.getWeight(), 0.0001);
       assertTrue(assignment.getScores().isEmpty());

    }

    @Test
    public void testAssignmentIdIncrease() {
        Assignment a1 = new Assignment("Exam01", 50);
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
        assertEquals(80.0,a1.calcAssignmentAvg(),0.0001);
    }
    @Test
    public void testCalcAssignmentAvgIgnoreNull() {
        Assignment a1 = new Assignment("Exam01", 100);
        a1.getScores().add(80);
        a1.getScores().add(90);
        a1.getScores().add(70);
        a1.getScores().add(null);
        assertEquals(80.0,a1.calcAssignmentAvg(),0.0001);
    }
    @Test
    public void testCalcAssignmentAvgNoScore() {
        Assignment a1 = new Assignment("Exam01", 100);
        assertEquals(0.0, a1.calcAssignmentAvg(),0.0001);
    }

    @Test
    public void testAssignmentGenerateRandomScores() {
        Assignment assignment = new Assignment("Exam01", 100);
      for (int i = 0; i < 100; i++) {
          assignment.getScores().add(null);
      }

      assignment.generateRandomScores();

      assertEquals(100,assignment.getScores().size());
      for (int i = 0; i < assignment.getScores().size(); i++) {
          Integer score = assignment.getScores().get(i);
          assertNotNull(score);
          assertTrue(score >= 0 && score <= 100, "Score out of range:" + score);
      }
    }

    @Test
    public void testAssignmentToString() {
        Assignment a1 = new Assignment("Exam01", 40);
        String s = a1.toString();
        assertTrue(s.contains("A01"));
        assertTrue(s.contains("Exam01"));
        assertTrue(s.contains("40.0"));
    }
}
