package order;

import constants.Endpoints;
import constants.Url;
import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class OrderSteps extends Url {

    @Step("Создать заказ")
    public Response create(String token, Order order) {
        return given()
                .header("Authorization", token)
                .contentType(ContentType.JSON)
                .body(order)
                .post(Endpoints.Order.ORDERS);
    }

    @Step("Получить историю заказов пользователя")
    public Response getUserOrders(String token) {
        return given()
                .header("Authorization", token)
                .get(Endpoints.Order.ORDERS);
    }
}
