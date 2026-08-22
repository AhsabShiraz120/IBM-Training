package task17;

/**
 * Demonstrates that "Customer" means something different in each bounded
 * context. Both classes are named Customer but live in separate packages
 * (task17.sales and task17.support), so they must be fully qualified or
 * imported explicitly - the compiler enforces that they never accidentally
 * collide or get mixed up.
 */
public class Task17Demo {
    public static void main(String[] args) {
        task17.sales.Customer salesCustomer =
                new task17.sales.Customer("CUST-100", "Acme Corp", "EMEA", "John Doe");
        salesCustomer.recordClosedDeal(15000.0);

        task17.support.Customer supportCustomer =
                new task17.support.Customer("CUST-100", "Jane at Acme Corp", "GOLD");
        supportCustomer.openTicket("Login issue on production environment");

        System.out.println("Sales context view:   " + salesCustomer);
        System.out.println("Support context view: " + supportCustomer);

        // Same real-world customer id (CUST-100), but each bounded context
        // models completely different attributes relevant to its own domain.
    }
}
