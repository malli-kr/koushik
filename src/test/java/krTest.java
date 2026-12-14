
//package koushik;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class krTest {

    kr cal = new kr();

    @Test
    public void testAddition() {
        assertEquals(15, cal.add(10, 5));
    }

    @Test
    public void testSubtraction() {
        assertEquals(5, cal.subtract(10, 5));
    }

    @Test
    public void testMultiplication() {
        assertEquals(50, cal.multiply(10, 5));
    }

    @Test
    public void testDivision() {
        assertEquals(2, cal.divide(10, 5));
    }

    @Test
    public void testDivisionByZero() {
        assertThrows(ArithmeticException.class,
                () -> cal.divide(10, 0));
    }
}
