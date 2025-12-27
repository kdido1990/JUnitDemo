package learngautomation;

import org.junit.Test;
import org.junit.Before;
import org.junit.Ignore;
import static org.junit.Assert.*;

public class CalculatorTest {
    private Calculator calc;

    @Before
    public void setUp() {
        calc = new Calculator();
    }

    @Test
    public void testAddition() {
        assertEquals(5, calc.add(2, 3));
    }

    @Test(expected = ArithmeticException.class)
    public void testDivisionByZero() {
        calc.divide(5, 0);
    }

    @Ignore("not ready yet")
    @Test
    public void testSubscription() {
        fail("not yet implemented");
    }
}
