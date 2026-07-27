import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class Demo01_Basic_UnitTest {

    @Test
    public void testAddReturnsSum() {
        Demo01_Calculator calculator = new Demo01_Calculator();

        int result = calculator.add(3, 4);

        assertEquals(7, result, "Expected 7 but actual is " + result);
    }

    @Test
    public void testAddReturnsSumOfTwoNumbers() {
        Demo01_Calculator calculator = new Demo01_Calculator();

        int result = calculator.add(3, 4);

        assertEquals(7, result, "Expected 7 but actual is " + result);
    }
}
