import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTimeout;
import java.time.Duration;

public class Demo4_TimeoutTest_PerformanceCheck {

    // PASS
    @Test
    void testQuickExecutionPass() {

        Demo4_PerformanceService service = new Demo4_PerformanceService();

        assertTimeout(Duration.ofMillis(500), () -> {
            service.quickOperation();
        });
    }

    // FAIL
    @Test
    void testSlowExecutionFail() {

        Demo4_PerformanceService service = new Demo4_PerformanceService();

        assertTimeout(Duration.ofMillis(500), () -> {
            service.slowOperation();
        });
    }

    // FAIL
    @Test
    void testUnrealisticTimeoutFail() {

        Demo4_PerformanceService service = new Demo4_PerformanceService();

        assertTimeout(Duration.ofMillis(50), () -> {
            service.quickOperation();
        });
    }
}