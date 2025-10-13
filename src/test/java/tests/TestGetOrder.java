package tests;

import account.Account;
import account.AccountSteps;
import order.Order;
import order.OrderIngredientSteps;
import order.OrderSteps;
import org.junit.jupiter.api.*;
import utils.TestAccountBuilder;

import static org.apache.http.HttpStatus.*;

public class TestGetOrder {

    private final AccountSteps accountSteps = new AccountSteps();
    private final OrderSteps orderSteps = new OrderSteps();
    private final OrderIngredientSteps ingredientSteps = new OrderIngredientSteps();
    private String token;

    @BeforeEach
    void setup() {
        Account account = TestAccountBuilder.randomAccount();
        token = accountSteps.register(account).jsonPath().getString("accessToken");
        Order order = new Order();
        order.setIngredients(ingredientSteps.pickIngredients());
        orderSteps.create(token, order);
    }

    @AfterEach
    void tearDown() {
        if (token != null) accountSteps.delete(token);
    }

    @Test
    @DisplayName("Получение истории заказов авторизованным пользователем")
    void getOrdersAuthorized() {
        orderSteps.getUserOrders(token).then().statusCode(SC_OK);
    }

    @Test
    @DisplayName("Получение истории без авторизации")
    void getOrdersUnauthorized() {
        orderSteps.getUserOrders("").then().statusCode(SC_UNAUTHORIZED);
    }
}
