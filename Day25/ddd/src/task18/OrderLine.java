package task18;

import java.math.BigDecimal;
import task16.Money;

/**
 * OrderLine entity - has its own identity (lineId) within the Order aggregate,
 * but its lifecycle is fully owned/managed by the Order aggregate root.
 */
public class OrderLine {

    private final String lineId;
    private final String productName;
    private final int quantity;
    private final Money unitPrice;

    public OrderLine(String lineId, String productName, int quantity, Money unitPrice) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("quantity must be positive");
        }
        this.lineId = lineId;
        this.productName = productName;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public String getLineId() {
        return lineId;
    }

    public String getProductName() {
        return productName;
    }

    public int getQuantity() {
        return quantity;
    }

    public Money getUnitPrice() {
        return unitPrice;
    }

    /** Money value object handles the actual multiplication safely. */
    public Money lineTotal() {
        return unitPrice.multiply(quantity);
    }

    @Override
    public String toString() {
        return "OrderLine{lineId='" + lineId + "', productName='" + productName
                + "', quantity=" + quantity + ", unitPrice=" + unitPrice
                + ", lineTotal=" + lineTotal() + "}";
    }
}
