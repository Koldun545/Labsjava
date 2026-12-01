package ru.dealercenter.domain;

import org.junit.jupiter.api.Test;
import ru.dealercenter.domain.user.AdminUser;
import ru.dealercenter.domain.user.CustomerUser;
import ru.dealercenter.domain.user.ManagerUser;
import ru.dealercenter.domain.user.UserRole;
import static org.junit.jupiter.api.Assertions.assertEquals;

class UserRoleTest {
    @Test
    void shouldAssignCorrectRolesToUserTypes() {
        assertEquals(UserRole.ADMIN, new AdminUser("admin", "Администратор").getRole());
        assertEquals(UserRole.MANAGER, new ManagerUser("manager", "Менеджер").getRole());
        assertEquals(UserRole.CUSTOMER, new CustomerUser("customer", "Клиент").getRole());
    }
}
