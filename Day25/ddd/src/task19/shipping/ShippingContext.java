package task19.shipping;

/**
 * Public integration point (contract) exposed by the Shipping bounded
 * context.
 */
public interface ShippingContext {

    /** Schedules a shipment for the given order, returns the shipment id. */
    String scheduleShipment(String orderId, String address);

    /** Returns the current shipment status for the given order. */
    String getShipmentStatus(String orderId);
}
