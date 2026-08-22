package task18;

import java.math.BigDecimal;
import task16.Money;

/**
 * Demonstrates the Order aggregate recalculating its total automatically
 * whenever OrderLines are added.
 */
public class Task18Demo {
    public static void main(String[] args) {
        Order order = new Order("ORD-001", "USD");
        System.out.println("New order total: " + order.getTotal());

        order.addLine("LINE-1", "Widget", 3, new Money(new BigDecimal("9.99"), "USD"));
        System.out.println("After adding 3 Widgets: " + order.getTotal());

        order.addLine("LINE-2", "Gadget", 1, new Money(new BigDecimal("49.50"), "USD"));
        System.out.println("After adding 1 Gadget: " + order.getTotal());

        order.removeLine("LINE-1");
        System.out.println("After removing Widget line: " + order.getTotal());

        for (OrderLine line : order.getLines()) {
            System.out.println("  " + line);
        }
    }
}
