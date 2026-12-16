import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DepartmentTest {

    @Test
    public void testValidDepartmentName() {
        assertTrue(Department.isDepartmentNameValid("Computer Science And Math"));
    }

    @Test
    public void testInvalidDepartmentName() {
        assertFalse(Department.isDepartmentNameValid("programming10"));
        assertFalse(Department.isDepartmentNameValid(""));
        assertFalse(Department.isDepartmentNameValid(null));
    }

    @Test
    public void testDepartmentConstructor() {
        Department department = new Department("computer science and math");

        assertEquals("Computer Science And Math", department.getDepartmentName());

        Department invalid = new Department("Math10");

        assertNull(invalid.getDepartmentName());
        assertNull(invalid.getDepartmentId());
    }

    @Test
    public void testSetDepartmentName() {
        Department department = new Department("Math");

        department.setDepartmentName("english");
        assertEquals("English", department.getDepartmentName());

        department.setDepartmentName("eng111");
        assertEquals("English", department.getDepartmentName());
    }

    @Test
    public void testDepartmentIdsIncrease() {
        Department first = new Department("English");
        Department second = new Department("French");

        int firstNumber = Integer.parseInt(first.getDepartmentId().substring(1));

        assertEquals(String.format("D%02d", firstNumber + 1),
                second.getDepartmentId());
    }
}
