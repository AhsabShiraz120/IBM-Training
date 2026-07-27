import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;

public class LifeCycleHookTest {

    @BeforeAll
    static void beforeAllTests() {
        System.out.println("Before All Tests");
    }

    @BeforeEach
    void setUp() {
        System.out.println("Setup - Runs Before Every Test");
    }

    @Test
    void test1() {
        System.out.println("Executing Test 1");
    }

    @Test
    void test2() {
        System.out.println("Executing Test 2");
    }

    @AfterEach
    void tearDown() {
        System.out.println("Tear Down - Runs After Every Test");
    }

    @AfterAll
    static void afterAllTests() {
        System.out.println("After All Tests");
    }
}
