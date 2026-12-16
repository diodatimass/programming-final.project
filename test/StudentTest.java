import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class StudentTest {

    @Test
    public void testStudentName() {
        Department department = new Department("History");
        Student student = new Student("massimo diodati", Gender.MALE, null, department);

        assertEquals("Massimo Diodati", student.getStudentName());

        student.setStudentName("sofia smith");
        assertEquals("Sofia Smith", student.getStudentName());
    }

    @Test
    public void testSimplifiedString() {
        Department department = new Department("History");
        Student student = new Student("massimo diodati", Gender.MALE, null, department);

        assertEquals(student.getStudentId() + " Massimo Diodati History",
                student.toSimplifiedString());
    }

    @Test
    public void testStudentToString() {
        Department department = new Department("History");
        Student student = new Student("Massimo Diodati", Gender.MALE, null, department);
        Course course = new Course("World History", 3, department);

        student.registerCourse(course);

        String result = student.toString();

        assertTrue(result.contains(student.getStudentId()));
        assertTrue(result.contains("Massimo Diodati"));
        assertTrue(result.contains("MALE"));
        assertTrue(result.contains(course.getCourseId()));
        assertTrue(result.contains("World History"));
        assertTrue(result.contains("History"));
    }

    @Test
    public void testStudentIdsIncrease()  {
        Department department = new Department("Math");

        Student first = new Student("John Doe", Gender.MALE, null, department);
        Student second = new Student("Ashley Brown", Gender.FEMALE, null, department);

        int firstNumber = Integer.parseInt(first.getStudentId().substring(1));

        assertEquals(String.format("S%06d", firstNumber + 1),
                second.getStudentId());
    }
}
