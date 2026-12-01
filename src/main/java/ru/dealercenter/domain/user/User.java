package ru.dealercenter.domain.user;

import java.util.Objects;

public abstract class User {
    private final String login;
    private final String fullName;

    protected User(String login, String fullName) {
        this.login = Objects.requireNonNull(login, "login");
        this.fullName = Objects.requireNonNull(fullName, "fullName");
    }

    public abstract UserRole getRole();
    public String getLogin() { return login; }
    public String getFullName() { return fullName; }
}
