package tests;

import models.login.LoginBodyModel;
import models.login.SuccessfulLoginResponseModel;
import models.registration.models_examples.records.RegistrationBodyModelRecords;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static io.restassured.http.ContentType.JSON;
import static java.lang.String.format;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.notNullValue;
import static specs.login.LoginSpecs.loginRequestSpec;
import static specs.login.LoginSpecs.successfulLoginResponseSpec;

public class LogoutTests extends BaseTest{
    String username = "rimma";
    String password = "rimma123";

    @Test
    public void successfulLogoutTest(){
        LoginBodyModel loginData = new LoginBodyModel(username, password);

        String refreshToken = given(loginRequestSpec)
                .body(loginData)
                .when()
                .post("/auth/token/")
                .then()
                .spec(successfulLoginResponseSpec)
                .extract().path("refresh");

// todo move to models and specs

        String logoutData = format("{\"refresh\": \"%s\"}", refreshToken);

        given()
                .log().all()
                .contentType(JSON)
                .body(logoutData)
                .basePath("/api/v1/")
                .when()
                .post("/auth/logout/")
                .then()
                .log().all()
                .statusCode(200);
         //todo check logoutResponse is empty
    }
    // todo add negative tests
}
