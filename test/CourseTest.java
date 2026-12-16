import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CourseTest {

    @Test
    public void testAssignmentWeights() {
        Department department = new Department("Computer Science And Math");
        Course course = new Course("Programming 1", 3, department);

        course.addAssignment("Quiz", 40);
        course.addAssignment("Exam", 50);

        assertFalse(course.isAssignmentWeightValid());

        course.addAssignment("Project", 10);

        assertTrue(course.isAssignmentWeightValid());
    }

    @Test
    public void testStudentsAverage() {
        Department department = new Department("Computer Science And Math");
        Course course = new Course("Programming", 3, department);
        Student student = new Student("Massimo Diodati", Gender.MALE, null, department);

        course.addAssignment("Quiz", 40);
        course.addAssignment("Test", 60);

        student.registerCourse(course);

        course.getAssignments().get(0).getScores().set(0, 80);
        course.getAssignments().get(1).getScores().set(0, 100);

        assertArrayEquals(new int[]{92}, course.calcStudentsAverage());
    }

    @Test
    public void testRegisterAndDropCourse() {
        Department department = new Department("English");
        Course course = new Course("French", 3, department);
        Student student = new Student("Massimo Diodati", Gender.MALE, null, department);

        course.addAssignment("Final Exam", 100);

        assertTrue(student.registerCourse(course));
        assertFalse(student.registerCourse(course));

        assertEquals(1, student.getRegisteredCourses().size());
        assertEquals(1, course.getRegisteredStudents().size());
        assertNull(course.getAssignments().get(0).getScores().get(0));

        assertTrue(student.dropCourse(course));
        assertFalse(student.dropCourse(course));

        assertTrue(student.getRegisteredCourses().isEmpty());
        assertTrue(course.getRegisteredStudents().isEmpty());
    }

    @Test
    public void testScoresAfterDroppingStudent() {
        Department department = new Department("History");
        Course course = new Course("World History", 3, department);

        Student first = new Student("Massimo Diodati", Gender.MALE, null, department);
        Student second = new Student("Sofia Smith", Gender.FEMALE, null, department);

        first.registerCourse(course);
        second.registerCourse(course);

        course.addAssignment("Final Exam", 100);

        course.getAssignments().get(0).getScores().set(0, 75);
        course.getAssignments().get(0).getScores().set(1, 90);

        first.dropCourse(course);

        assertEquals(1, course.getRegisteredStudents().size());
        assertEquals(second, course.getRegisteredStudents().get(0));
        assertEquals(Integer.valueOf(90),
                course.getAssignments().get(0).getScores().get(0));
    }

    @Test
    public void testCourseNameAndSimplifiedString() {
        Department department = new Department("History");
        Course course = new Course("world history", 3, department);

        assertEquals("World History", course.getCourseName());

        course.setCourseName("roman history");
        assertEquals("Roman History", course.getCourseName());

        assertEquals(course.getCourseId() + " Roman History 3.0 History",
                course.toSimplifiedString());
    }

    @Test
    public void testCourseToString() {
        Department department = new Department("History");
        Course course = new Course("World History", 3, department);
        Student student = new Student("Massimo Diodati", Gender.MALE, null, department);

        course.addAssignment("Final Exam", 100);
        student.registerCourse(course);

        String result = course.toString();

        assertTrue(result.contains(course.getCourseId()));
        assertTrue(result.contains("World History"));
        assertTrue(result.contains("History"));
        assertTrue(result.contains("Final Exam"));
        assertTrue(result.contains(student.toSimplifiedString()));
        assertTrue(result.contains("Assignment weights valid: true"));
    }

    @Test
    public void testCourseIdsIncrease() {
        Department department = new Department("Physics");

        Course first = new Course("Mechanics", 3, department);
        Course second = new Course("Calculus", 3, department);

        String[] parts = first.getCourseId().split("-");
        int firstNumber = Integer.parseInt(parts[2]);

        assertEquals("C-" + department.getDepartmentId() + "-"
                        + String.format("%02d", firstNumber + 1),
                second.getCourseId());
    }

    @Test
    public void testDuplicateStudentRegistration() {
        Department department = new Department("Science");
        Course course = new Course("Chemistry", 3, department);
        Student student = new Student("Massimo Diodati", Gender.MALE, null, department);

        assertTrue(course.registerStudent(student));
        assertFalse(course.registerStudent(student));

        assertEquals(1, course.getRegisteredStudents().size());
    }
}
