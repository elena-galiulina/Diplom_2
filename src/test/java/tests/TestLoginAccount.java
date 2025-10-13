package tests;

import account.Account;
import account.AccountSteps;
import io.qameta.allure.Description;
import org.junit.jupiter.api.*;
import utils.TestAccountBuilder;

import static org.apache.http.HttpStatus.SC_OK;
import static org.apache.http.HttpStatus.SC_UNAUTHORIZED;

public class TestLoginAccount {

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
    @DisplayName("Успешный логин")
    @Description("Авторизация существующего пользователя")
    void loginSuccess() {
        steps.login(account).then().statusCode(SC_OK);
    }

    @Test
    @DisplayName("Неверный пароль")
    void loginWrongPassword() {
        Account wrong = new Account(account.getEmail(), account.getName(), "wrongPass");
        steps.login(wrong).then().statusCode(SC_UNAUTHORIZED);
    }
}
