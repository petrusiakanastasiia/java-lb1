package ua.model;

import ua.util.Utils;
import java.util.Objects;

public class Customer extends BaseEntity {
    private String firstName;
    private String lastName;
    private String email;

    public Customer(String firstName, String lastName, String email) {
        super();
        setFirstName(firstName);
        setLastName(lastName);
        setEmail(email);
    }

    public static Customer registerNew(String firstName, String lastName, String email) {
        return new Customer(firstName, lastName, email);
    }

    public void setFirstName(String firstName) {
        Utils.validateString(firstName, "Ім'я");
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        Utils.validateString(lastName, "Прізвище");
        this.lastName = lastName;
    }

    public void setEmail(String email) {
        Utils.validateEmail(email);
        this.email = email;
    }

    public String getEmail() { return email; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Customer customer = (Customer) o;
        return Objects.equals(email, customer.email);
    }

    @Override
    public int hashCode() {
        return Objects.hash(email);
    }

    @Override
    public String toString() {
        return String.format("Customer [ID: %s, Name: %s %s, Email: %s]", id, firstName, lastName, email);
    }
}