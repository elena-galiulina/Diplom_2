package utils;

import account.Account;
import java.util.UUID;

public class TestAccountBuilder {

    public static Account randomAccount() {
        String id = UUID.randomUUID().toString().substring(0, 8);
        return new Account("user" + id + "@test.com", "User_" + id, "Pass@" + id);
    }

    public static Account withoutEmail() {
        return new Account(null, "User_" + UUID.randomUUID().toString().substring(0, 6), "Pass@123");
    }

    public static Account withoutPassword() {
        return new Account("noPass@test.com", "User_" + UUID.randomUUID().toString().substring(0, 6), null);
    }

    public static Account withoutName() {
        return new Account("noName@test.com", null, "Pass@123");
    }
}
