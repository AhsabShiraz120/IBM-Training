package task19.billing;

import java.util.HashMap;
import java.util.Map;

/**
 * Internal implementation of the Billing bounded context. Only
 * BillingContext (the interface) is meant to be consumed by other
 * bounded contexts.
 */
public class BillingService implements BillingContext {

    private final Map<String, Double> paidInvoicesByOrderId = new HashMap<>();
    private int invoiceSequence = 0;

    @Override
    public String createInvoice(String orderId, double amount) {
        invoiceSequence++;
        String invoiceId = "INV-" + invoiceSequence;
        // In this simple demo, invoices are marked paid immediately on creation.
        paidInvoicesByOrderId.put(orderId, amount);
        System.out.println("[Billing] Created " + invoiceId + " for order " + orderId + " amount=" + amount);
        return invoiceId;
    }

    @Override
    public boolean isInvoicePaid(String orderId) {
        return paidInvoicesByOrderId.containsKey(orderId);
    }
}
