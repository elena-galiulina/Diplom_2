package tests;

import account.Account;
import account.AccountSteps;
import org.junit.jupiter.api.*;
import utils.TestAccountBuilder;

import java.util.UUID;

import static org.apache.http.HttpStatus.*;

public class TestUpdateAccount {
    private final AccountSteps steps = new AccountSteps();
    private String token;
    private Account account;

    @BeforeEach
    void setup() {
        account = TestAccountBuilder.randomAccount();
        token = steps.register(account).jsonPath().getString("accessToken");
    }

    @AfterEach
    void cleanUp() {
        if (token != null) steps.delete(token);
    }

    @Test
    @DisplayName("Обновить email с авторизацией")
    void updateEmailAuthorized() {
        String newEmail = "user" + UUID.randomUUID().toString().substring(0, 6) + "@mail.com";
        Account updated = new Account(newEmail, account.getName(), account.getPassword());
        steps.update(token, updated).then().statusCode(SC_OK);
    }

    @Test
    @DisplayName("Попытка обновления без авторизации")
    void updateWithoutAuth() {
        steps.update("", account).then().statusCode(SC_UNAUTHORIZED);
    }
}
