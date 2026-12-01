package ru.dealercenter.domain.user;

public class CustomerUser extends User {
    public CustomerUser(String login, String fullName) { super(login, fullName); }
    @Override
    public UserRole getRole() { return UserRole.CUSTOMER; }
}
