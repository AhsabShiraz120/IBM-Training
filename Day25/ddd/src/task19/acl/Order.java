package task19.acl;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import task16.Money;

/**
 * Clean domain model used inside the MODERN bounded context. This is the
 * shape the modern domain expects - it knows nothing about the legacy
 * system's field names, formats, or units.
 */
public class Order {

    private final String customerId;
    private final LocalDate orderDate;
    private final Money total;

    public Order(String customerId, LocalDate orderDate, Money total) {
        this.customerId = customerId;
        this.orderDate = orderDate;
        this.total = total;
    }

    public String getCustomerId() {
        return customerId;
    }

    public LocalDate getOrderDate() {
        return orderDate;
    }

    public Money getTotal() {
        return total;
    }

    @Override
    public String toString() {
        return "Order{customerId='" + customerId + "', orderDate=" + orderDate + ", total=" + total + "}";
    }

    static final DateTimeFormatter LEGACY_DATE_FORMAT = DateTimeFormatter.ofPattern("yyyyMMdd");
}
