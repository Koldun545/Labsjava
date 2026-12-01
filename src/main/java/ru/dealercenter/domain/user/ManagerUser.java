package ru.dealercenter.domain.user;

public class ManagerUser extends User {
    public ManagerUser(String login, String fullName) { super(login, fullName); }
    @Override
    public UserRole getRole() { return UserRole.MANAGER; }
}
