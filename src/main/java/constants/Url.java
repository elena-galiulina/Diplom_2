package constants;

import io.restassured.RestAssured;

public abstract class Url {
    protected static final String BASE_URL = "https://stellarburgers.education-services.ru/";

    static {
        RestAssured.baseURI = BASE_URL;
    }
}
