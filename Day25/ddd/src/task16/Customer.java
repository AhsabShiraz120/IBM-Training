package task16;

import java.util.Objects;

/**
 * Customer entity - identity is based solely on the unique id.
 * Two Customer instances are considered "the same" customer if they share
 * the same id, even if all other attributes (e.g. name) differ.
 */
public class Customer {

    private final String id;
    private String name;

    public Customer(String id, String name) {
        this.id = Objects.requireNonNull(id, "id must not be null");
        this.name = Objects.requireNonNull(name, "name must not be null");
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = Objects.requireNonNull(name, "name must not be null");
    }

    /**
     * Identity equality: entities are equal when their identifiers match,
     * regardless of any other attribute value.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Customer)) return false;
        Customer other = (Customer) o;
        return id.equals(other.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }

    @Override
    public String toString() {
        return "Customer{id='" + id + "', name='" + name + "'}";
    }
}
