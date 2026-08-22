package task19.shipping;

import java.util.HashMap;
import java.util.Map;
import task19.billing.BillingContext;

/**
 * Internal implementation of the Shipping bounded context.
 *
 * This is a Customer-Supplier relationship in context-mapping terms:
 * Shipping (downstream/customer) depends on Billing (upstream/supplier)
 * being paid before it will schedule a shipment. Shipping only talks to
 * Billing through the published BillingContext interface.
 */
public class ShippingService implements ShippingContext {

    private final BillingContext billingContext;
    private final Map<String, String> shipmentStatusByOrderId = new HashMap<>();
    private int shipmentSequence = 0;

    public ShippingService(BillingContext billingContext) {
        this.billingContext = billingContext;
    }

    @Override
    public String scheduleShipment(String orderId, String address) {
        if (!billingContext.isInvoicePaid(orderId)) {
            throw new IllegalStateException("Cannot ship order " + orderId + ": invoice not paid");
        }
        shipmentSequence++;
        String shipmentId = "SHIP-" + shipmentSequence;
        shipmentStatusByOrderId.put(orderId, "SCHEDULED");
        System.out.println("[Shipping] Scheduled " + shipmentId + " for order " + orderId + " to " + address);
        return shipmentId;
    }

    @Override
    public String getShipmentStatus(String orderId) {
        return shipmentStatusByOrderId.getOrDefault(orderId, "NOT_SCHEDULED");
    }
}
