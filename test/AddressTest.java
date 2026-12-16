import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AddressTest {

    @Test
    public void testValidPostalCode() {
        assertTrue(Address.isPostalCodeValid("C7R2A3"));
    }

    @Test
    public void testInvalidPostalCode() {
        assertFalse(Address.isPostalCodeValid("ABC123"));
        assertFalse(Address.isPostalCodeValid("A1B2"));
        assertFalse(Address.isPostalCodeValid(null));
    }
}
