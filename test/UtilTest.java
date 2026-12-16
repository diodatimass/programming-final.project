import org.junit.jupiter.api.Test;
import util.Util;
import static org.junit.jupiter.api.Assertions.*;

public class UtilTest {

    @Test
    public void testTitleCase() {
        assertEquals("Computer Science And Math", Util.toTitleCase("computer science and math"));
        assertEquals("Calculus Math", Util.toTitleCase("cALCULUS mATH"));
    }

    @Test
    public void testTitleCaseWithNull() {
        assertNull(Util.toTitleCase(null));
    }

    @Test
    public void testExtraSpaces() {
        assertEquals("Computer Science And Math", Util.toTitleCase("  computer   science  and   math   "));
    }
}
