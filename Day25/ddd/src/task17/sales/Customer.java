package task17.sales;

import java.util.Objects;

/**
 * Customer as understood inside the SALES bounded context.
 * Here a "Customer" is a sales lead / account with attributes relevant
 * to closing deals and managing accounts.
 */
public class Customer {

    private final String id;
    private String companyName;
    private String salesRegion;
    private String accountManager;
    private double lifetimeDealValue;

    public Customer(String id, String companyName, String salesRegion, String accountManager) {
        this.id = Objects.requireNonNull(id);
        this.companyName = Objects.requireNonNull(companyName);
        this.salesRegion = salesRegion;
        this.accountManager = accountManager;
        this.lifetimeDealValue = 0.0;
    }

    public String getId() {
        return id;
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getSalesRegion() {
        return salesRegion;
    }

    public String getAccountManager() {
        return accountManager;
    }

    public double getLifetimeDealValue() {
        return lifetimeDealValue;
    }

    public void recordClosedDeal(double amount) {
        this.lifetimeDealValue += amount;
    }

    @Override
    public String toString() {
        return "sales.Customer{id='" + id + "', companyName='" + companyName
                + "', salesRegion='" + salesRegion + "', accountManager='" + accountManager
                + "', lifetimeDealValue=" + lifetimeDealValue + "}";
    }
}
