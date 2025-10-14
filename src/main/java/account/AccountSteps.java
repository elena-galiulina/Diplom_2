package account;

import constants.Endpoints;
import constants.Url;
import io.qameta.allure.Description;
import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class AccountSteps extends Url {

    @Step("Создать нового пользователя")
    @Description("Регистрация нового пользователя")
    public Response register(Account account) {
        return given()
                .contentType(ContentType.JSON)
                .body(account)
                .when()
                .post(Endpoints.Account.REGISTER);
    }

    @Step("Авторизоваться пользователем {account.email}")
    public Response login(Account account) {
        return given()
                .contentType(ContentType.JSON)
                .body(account)
                .when()
                .post(Endpoints.Account.LOGIN);
    }

    @Step("Обновить данные пользователя")
    public Response update(String token, Account updatedAccount) {
        return given()
                .header("Authorization", token)
                .contentType(ContentType.JSON)
                .body(updatedAccount)
                .when()
                .patch(Endpoints.Account.USER);
    }

    @Step("Удалить пользователя")
    public Response delete(String token) {
        return given()
                .header("Authorization", token)
                .delete(Endpoints.Account.USER);
    }
}
