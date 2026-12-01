package ru.dealercenter.domain;

import java.time.LocalDate;
import java.util.Objects;

public class Customer implements Identifiable {
    private final String fullName;
    private final LocalDate birthDate;
    private final String phone;
    private final String email;
    private final String address;

    public Customer(String fullName, LocalDate birthDate, String phone, String email, String address) {
        this.fullName = Objects.requireNonNull(fullName, "fullName");
        this.birthDate = Objects.requireNonNull(birthDate, "birthDate");
        this.phone = phone;
        this.email = email;
        this.address = address;
    }

    @Override
    public String getId() { return fullName + "|" + birthDate; }

    public String getFullName() { return fullName; }
    public LocalDate getBirthDate() { return birthDate; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }
    public String getAddress() { return address; }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof Customer customer)) return false;
        return fullName.equals(customer.fullName) && birthDate.equals(customer.birthDate);
    }

    @Override
    public int hashCode() { return Objects.hash(fullName, birthDate); }
}
