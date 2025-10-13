package tests;

import account.Account;
import account.AccountSteps;
import io.qameta.allure.Description;
import io.restassured.response.Response;
import org.junit.jupiter.api.*;
import utils.TestAccountBuilder;

import static org.apache.http.HttpStatus.SC_FORBIDDEN;
import static org.apache.http.HttpStatus.SC_OK;
import static org.hamcrest.Matchers.equalTo;

@TestMethodOrder(MethodOrderer.DisplayName.class)
public class TestCreateAccount {

    private final AccountSteps steps = new AccountSteps();
    private String token;

    @AfterEach
    void cleanUp() {
        if (token != null) steps.delete(token);
    }

    @Test
    @DisplayName("Успешное создание пользователя")
    @Description("Создаем уникального пользователя и проверяем success=true")
    void createUserSuccess() {
        Account user = TestAccountBuilder.randomAccount();
        Response res = steps.register(user);
        res.then().statusCode(SC_OK).body("success", equalTo(true));
        token = steps.login(user).jsonPath().getString("accessToken");
    }

    @Test
    @DisplayName("Создание дубликата пользователя")
    void createDuplicateUser() {
        Account user = TestAccountBuilder.randomAccount();
        steps.register(user).then().statusCode(SC_OK);
        steps.register(user).then().statusCode(SC_FORBIDDEN);
    }

    @Test
    @DisplayName("Без email")
    void createUserWithoutEmail() {
        steps.register(TestAccountBuilder.withoutEmail()).then().statusCode(SC_FORBIDDEN);
    }

    @Test
    @DisplayName("Без пароля")
    void createUserWithoutPassword() {
        steps.register(TestAccountBuilder.withoutPassword()).then().statusCode(SC_FORBIDDEN);
    }

    @Test
    @DisplayName("Без имени")
    void createUserWithoutName() {
        steps.register(TestAccountBuilder.withoutName()).then().statusCode(SC_FORBIDDEN);
    }
}
