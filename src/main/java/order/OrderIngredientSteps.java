package order;

import constants.Endpoints;
import constants.Url;
import io.qameta.allure.Step;
import io.restassured.response.Response;

import java.util.List;

import static io.restassured.RestAssured.given;

public class OrderIngredientSteps extends Url {

    @Step("Получить список ингредиентов")
    public Response getIngredients() {
        return given().get(Endpoints.Order.INGREDIENTS);
    }

    @Step("Выбрать несколько ингредиентов из списка")
    public List<String> pickIngredients() {
        List<String> all = getIngredients().then().extract().path("data._id");
        return all.subList(0, Math.min(all.size(), 3));
    }
}
