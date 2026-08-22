# Task 19 — Context Mapping Notes

## Partnership vs Customer-Supplier

- **Partnership**: two bounded-context teams have a mutual dependency and
  succeed or fail together, so they coordinate development jointly and
  negotiate the shared contract as equals (neither side unilaterally
  dictates the model).
- **Customer-Supplier**: one context (the supplier, upstream) provides a
  contract that the other context (the customer, downstream) depends on.
  The supplier has more influence over the contract shape, but should
  still consider the customer's needs; the customer adapts to what the
  supplier exposes.

In this implementation, `ShippingService` (downstream/customer) depends on
`BillingContext` (upstream/supplier) confirming payment before scheduling
a shipment — a Customer-Supplier relationship. Both contexts communicate
only through published interfaces (`BillingContext`, `ShippingContext`),
never through each other's internals.

## Anti-Corruption Layer (ACL)

`task19.acl.LegacyOrderTranslator` sits between a legacy system
(`LegacyOrderRecord`, with cryptic field names, cents-as-long amounts, and
raw string dates) and the modern domain model (`task19.acl.Order`, with a
`Money` value object and a proper `LocalDate`). The ACL absorbs all
legacy-specific translation logic so the modern bounded context's model
stays clean and is never polluted by legacy naming/format decisions.
