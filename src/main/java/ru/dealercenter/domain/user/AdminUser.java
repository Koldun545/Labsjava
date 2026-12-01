package ru.dealercenter.domain.user;

public class AdminUser extends User {
    public AdminUser(String login, String fullName) { super(login, fullName); }
    @Override
    public UserRole getRole() { return UserRole.ADMIN; }
}
