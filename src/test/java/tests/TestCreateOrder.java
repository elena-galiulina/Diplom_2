package tests;

import account.Account;
import account.AccountSteps;
import order.Order;
import order.OrderIngredientSteps;
import order.OrderSteps;
import org.junit.jupiter.api.*;
import utils.TestAccountBuilder;

import static org.apache.http.HttpStatus.*;

public class TestCreateOrder {

    private final AccountSteps accountSteps = new AccountSteps();
    private final OrderSteps orderSteps = new OrderSteps();
    private final OrderIngredientSteps ingredientSteps = new OrderIngredientSteps();
    private String token;
    private Order order;

    @BeforeEach
    void setup() {
        Account account = TestAccountBuilder.randomAccount();
        token = accountSteps.register(account).jsonPath().getString("accessToken");
        order = new Order();
        order.setIngredients(ingredientSteps.pickIngredients());
    }

    @AfterEach
    void tearDown() {
        if (token != null) accountSteps.delete(token);
    }

    @Test
    @DisplayName("Создание заказа с авторизацией")
    void createOrderAuthorized() {
        orderSteps.create(token, order).then().statusCode(SC_OK);
    }

    @Test
    @DisplayName("Создание заказа без ингредиентов — 400")
    void createOrderNoIngredients() {
        order.setIngredients(null);
        orderSteps.create(token, order).then().statusCode(SC_BAD_REQUEST);
    }
}
