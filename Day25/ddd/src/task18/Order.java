package task18;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import task16.Money;

/**
 * Order aggregate root. All modifications to OrderLines go through this
 * root, which is responsible for enforcing the aggregate's invariants
 * (e.g. a currency-consistent, always up-to-date total).
 */
public class Order {

    private final String orderId;
    private final String currencyCode;
    private final List<OrderLine> lines = new ArrayList<>();
    private Money total;

    public Order(String orderId, String currencyCode) {
        this.orderId = Objects.requireNonNull(orderId);
        this.currencyCode = Objects.requireNonNull(currencyCode);
        this.total = new Money(BigDecimal.ZERO, currencyCode);
    }

    public String getOrderId() {
        return orderId;
    }

    public List<OrderLine> getLines() {
        return Collections.unmodifiableList(lines);
    }

    public Money getTotal() {
        return total;
    }

    /**
     * Adds a new line to the order and recalculates the total, enforcing
     * the invariant that the order's total always reflects its lines and
     * that every line uses the order's currency.
     */
    public void addLine(String lineId, String productName, int quantity, Money unitPrice) {
        if (!unitPrice.getCurrency().getCurrencyCode().equals(currencyCode)) {
            throw new IllegalArgumentException(
                    "Line currency (" + unitPrice.getCurrency() + ") must match order currency (" + currencyCode + ")");
        }
        lines.add(new OrderLine(lineId, productName, quantity, unitPrice));
        recalculateTotal();
    }

    public void removeLine(String lineId) {
        lines.removeIf(line -> line.getLineId().equals(lineId));
        recalculateTotal();
    }

    private void recalculateTotal() {
        Money sum = new Money(BigDecimal.ZERO, currencyCode);
        for (OrderLine line : lines) {
            sum = sum.add(line.lineTotal());
        }
        this.total = sum;
    }

    @Override
    public String toString() {
        return "Order{orderId='" + orderId + "', lines=" + lines.size() + ", total=" + total + "}";
    }
}
