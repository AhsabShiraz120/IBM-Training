package task17.support;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Customer as understood inside the SUPPORT bounded context.
 * Here a "Customer" is someone raising tickets, with attributes relevant
 * to service level and issue history rather than sales figures.
 */
public class Customer {

    private final String id;
    private String contactName;
    private String supportTier; // e.g. BASIC, GOLD, PLATINUM
    private final List<String> ticketHistory = new ArrayList<>();

    public Customer(String id, String contactName, String supportTier) {
        this.id = Objects.requireNonNull(id);
        this.contactName = Objects.requireNonNull(contactName);
        this.supportTier = supportTier;
    }

    public String getId() {
        return id;
    }

    public String getContactName() {
        return contactName;
    }

    public String getSupportTier() {
        return supportTier;
    }

    public List<String> getTicketHistory() {
        return List.copyOf(ticketHistory);
    }

    public void openTicket(String ticketDescription) {
        ticketHistory.add(ticketDescription);
    }

    @Override
    public String toString() {
        return "support.Customer{id='" + id + "', contactName='" + contactName
                + "', supportTier='" + supportTier + "', openTickets=" + ticketHistory.size() + "}";
    }
}
