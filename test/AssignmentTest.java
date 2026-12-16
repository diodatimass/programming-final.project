import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AssignmentTest {

    @Test
    public void testAssignmentAverage() {
        Assignment assignment = new Assignment("Quiz", 20);

        assignment.getScores().add(70);
        assignment.getScores().add(90);
        assignment.getScores().add(null);

        assertEquals(80.0, assignment.calcAssignmentAvg(), 0.001);
    }

    @Test
    public void testAverageWithoutScores() {
        Assignment assignment = new Assignment("Exam", 50);

        assertEquals(0.0, assignment.calcAssignmentAvg(), 0.001);
    }

    @Test
    public void testAssignmentToString() {
        Assignment assignment = new Assignment("Quiz", 25);
        String result = assignment.toString();

        assertTrue(result.contains(assignment.getAssignmentId()));
        assertTrue(result.contains("Quiz"));
        assertTrue(result.contains("25"));
    }
}
