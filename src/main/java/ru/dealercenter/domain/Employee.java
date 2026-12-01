package ru.dealercenter.domain;

import java.time.LocalDate;
import java.util.Objects;

public class Employee implements Identifiable {
    private final String fullName;
    private final LocalDate birthDate;
    private final String position;
    private final String phone;
    private final LocalDate hireDate;

    public Employee(String fullName, LocalDate birthDate, String position, String phone, LocalDate hireDate) {
        this.fullName = Objects.requireNonNull(fullName, "fullName");
        this.birthDate = Objects.requireNonNull(birthDate, "birthDate");
        this.position = Objects.requireNonNull(position, "position");
        this.phone = phone;
        this.hireDate = Objects.requireNonNull(hireDate, "hireDate");
    }

    @Override
    public String getId() { return fullName + "|" + birthDate; }
    public String getFullName() { return fullName; }
    public LocalDate getBirthDate() { return birthDate; }
    public String getPosition() { return position; }
    public String getPhone() { return phone; }
    public LocalDate getHireDate() { return hireDate; }
}
