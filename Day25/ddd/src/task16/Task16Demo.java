package task16;

import java.math.BigDecimal;

/**
 * Demo: Customer entity identity is preserved when attributes change, and
 * Money value objects are compared by value rather than reference.
 */
public class Task16Demo {
    public static void main(String[] args) {
        Customer customer = new Customer("CUST-001", "Alice Johnson");
        System.out.println("Before update: " + customer);

        Customer sameCustomerDifferentName = new Customer("CUST-001", "Alice Smith");
        // Same id -> same identity, even though the name attribute differs
        System.out.println("Identity preserved (equals by id only): "
                + customer.equals(sameCustomerDifferentName));

        customer.setName("Alice Smith-Jones");
        System.out.println("After update: " + customer);
        System.out.println("Id unchanged: " + customer.getId());

        // Money value object demo
        Money price1 = new Money(new BigDecimal("19.99"), "USD");
        Money price2 = new Money(new BigDecimal("19.99"), "USD");
        System.out.println("\nMoney equality (value-based): " + price1.equals(price2));
        System.out.println("price1 == price2 (reference): " + (price1 == price2));

        Money total = price1.add(price2);
        System.out.println("price1 + price2 = " + total);
    }
}
