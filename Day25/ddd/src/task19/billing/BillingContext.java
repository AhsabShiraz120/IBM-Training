package task19.billing;

/**
 * Public integration point (contract) exposed by the Billing bounded
 * context. Shipping (or any other context) integrates with Billing only
 * through this interface - never through Billing's internal classes.
 */
public interface BillingContext {

    /** Returns true if the invoice for the given order has been fully paid. */
    boolean isInvoicePaid(String orderId);

    /** Creates an invoice for the given order and amount, returns the invoice id. */
    String createInvoice(String orderId, double amount);
}
