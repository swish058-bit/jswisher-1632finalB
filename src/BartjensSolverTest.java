import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class BartjensSolverTest {

    @Test
    public void testValidNumber() {
        assertTrue(BartjensSolver.isValid("2100-100"));
    }

    @Test
    public void testLeadingZero() {
        assertFalse(BartjensSolver.isValid("01+5"));
    }

    @Test
    public void testSingleZero() {
        assertTrue(BartjensSolver.isValid("0+2000"));
    }

    @Test
    public void testSimpleAddition() {
        assertEquals(2000,
                BartjensSolver.evaluate("1000+1000"));
    }

    @Test
    public void testSimpleSubtraction() {
        assertEquals(2000,
                BartjensSolver.evaluate("3000-1000"));
    }

    @Test
    public void testMultiplication() {
        assertEquals(2000,
                BartjensSolver.evaluate("2*1000"));
    }

    @Test
    public void testOrderOfOperations() {
        assertEquals(14,
                BartjensSolver.evaluate("2+3*4"));
    }

    @Test
    public void testMultipleMultiplications() {
        assertEquals(2000,
                BartjensSolver.evaluate("2*10*100"));
    }

    @Test
    public void testLargeNumber() {
        assertEquals(2100100,
                BartjensSolver.evaluate("2100100"));
    }

    @Test
    public void testZeroResult() {
        assertEquals(0,
                BartjensSolver.evaluate("100-100"));
    }
}