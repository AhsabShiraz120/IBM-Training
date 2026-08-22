package task19;

import task19.acl.LegacyOrderRecord;
import task19.acl.LegacyOrderTranslator;
import task19.acl.Order;
import task19.billing.BillingContext;
import task19.billing.BillingService;
import task19.shipping.ShippingContext;
import task19.shipping.ShippingService;

/**
 * Demonstrates:
 * 1. Two bounded contexts (Billing and Shipping) integrating through
 *    published interfaces (context mapping / Customer-Supplier).
 * 2. An Anti-Corruption Layer translating a legacy record into the
 *    modern domain model without leaking legacy concepts.
 */
public class Task19Demo {
    public static void main(String[] args) {
        // --- Billing / Shipping integration ---
        BillingContext billing = new BillingService();
        ShippingContext shipping = new ShippingService(billing);

        String orderId = "ORD-500";
        billing.createInvoice(orderId, 149.99);
        String shipmentId = shipping.scheduleShipment(orderId, "123 Main St, Springfield");
        System.out.println("Shipment status: " + shipping.getShipmentStatus(orderId) + " (" + shipmentId + ")");

        // --- Anti-Corruption Layer demo ---
        LegacyOrderRecord legacyRecord = new LegacyOrderRecord("000123", "20240115", 199900L, "USD");
        LegacyOrderTranslator translator = new LegacyOrderTranslator();
        Order modernOrder = translator.translate(legacyRecord);

        System.out.println("\nLegacy record: CUST_NO=" + legacyRecord.CUST_NO
                + " ORD_DT=" + legacyRecord.ORD_DT + " AMT_CENTS=" + legacyRecord.AMT_CENTS);
        System.out.println("Translated modern order: " + modernOrder);
    }
}
