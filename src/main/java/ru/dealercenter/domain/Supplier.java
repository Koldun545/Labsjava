package ru.dealercenter.domain;

import java.util.Objects;

public class Supplier implements Identifiable {
    private final String name;
    private final String taxId;
    private final String phone;
    private final String address;

    public Supplier(String name, String taxId, String phone, String address) {
        this.name = Objects.requireNonNull(name, "name");
        this.taxId = Objects.requireNonNull(taxId, "taxId");
        this.phone = phone;
        this.address = address;
    }

    @Override
    public String getId() {
        return name + "|" + taxId;
    }

    public String getName() { return name; }
    public String getTaxId() { return taxId; }
    public String getPhone() { return phone; }
    public String getAddress() { return address; }
}
