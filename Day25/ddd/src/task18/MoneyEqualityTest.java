package task18;

import java.math.BigDecimal;
import task16.Money;

/**
 * Test case verifying that two Money value objects created separately, but
 * with the same amount and currency, are equal - confirming Money is
 * compared by value rather than by reference/identity.
 *
 * Run with assertions enabled: java -ea task18.MoneyEqualityTest
 */
public class MoneyEqualityTest {

    public static void main(String[] args) {
        testEqualMoneyValuesAreEqual();
        testDifferentAmountsAreNotEqual();
        testDifferentCurrenciesAreNotEqual();
        testHashCodeConsistentWithEquals();
        System.out.println("All MoneyEqualityTest cases passed.");
    }

    static void testEqualMoneyValuesAreEqual() {
        Money a = new Money(new BigDecimal("100.00"), "USD");
        Money b = new Money(new BigDecimal("100.00"), "USD");

        assert a != b : "sanity check: must be distinct object instances";
        assert a.equals(b) : "Money objects with same amount and currency should be equal";
        assert b.equals(a) : "equals must be symmetric";
        System.out.println("PASS: equal amount+currency -> equal Money objects");
    }

    static void testDifferentAmountsAreNotEqual() {
        Money a = new Money(new BigDecimal("100.00"), "USD");
        Money b = new Money(new BigDecimal("50.00"), "USD");

        assert !a.equals(b) : "Money objects with different amounts must not be equal";
        System.out.println("PASS: different amounts -> not equal");
    }

    static void testDifferentCurrenciesAreNotEqual() {
        Money a = new Money(new BigDecimal("100.00"), "USD");
        Money b = new Money(new BigDecimal("100.00"), "EUR");

        assert !a.equals(b) : "Money objects with different currencies must not be equal";
        System.out.println("PASS: different currencies -> not equal");
    }

    static void testHashCodeConsistentWithEquals() {
        Money a = new Money(new BigDecimal("19.99"), "USD");
        Money b = new Money(new BigDecimal("19.99"), "USD");

        assert a.equals(b) : "precondition: objects must be equal";
        assert a.hashCode() == b.hashCode() : "equal objects must have equal hash codes";
        System.out.println("PASS: equal Money objects produce equal hash codes");
    }
}
