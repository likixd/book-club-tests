package tests;

import models.login.LoginBodyModel;
import models.logout.EmptyTokenLogoutResponseModel;
import models.logout.LogoutBodyModel;
import models.logout.WrongTokenLogoutResponseModel;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static java.lang.String.format;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.*;
import static specs.login.LoginSpecs.loginRequestSpec;
import static specs.login.LoginSpecs.successfulLoginResponseSpec;
import static specs.logout.LogoutSpecs.*;
import static tests.TestData.*;

public class LogoutTests extends BaseTest{

    @Test
    public void successfulLogoutTest(){
        LoginBodyModel loginData = new LoginBodyModel(LOGIN_USERNAME, LOGIN_PASSWORD);

        String refreshToken = given(loginRequestSpec)
                .body(loginData)
                .when()
                .post("/auth/token/")
                .then()
                .spec(successfulLoginResponseSpec)
                .extract().path("refresh");

// todo move to models and specs

        String logoutData = format("{\"refresh\": \"%s\"}", refreshToken);

                given(logoutRequestSpec)
                .body(logoutData)
                .when()
                .post("/auth/logout/")
                .then()
                .spec(successfulLogoutResponseSpec)
                        .body(equalTo("{}"));
         //todo check logoutResponse is empty
    }

    // todo add negative tests
    @Test
    public void wrongTokenLogoutTest(){
        LogoutBodyModel wrongToken = new LogoutBodyModel(LOGOUT_WRONG_TOKEN);

        WrongTokenLogoutResponseModel logoutResponse = given(logoutRequestSpec)
                .body(wrongToken)
                .when()
                .post("/auth/logout/")
                .then()
                .spec(wrongTokenResponseSpec)
                .extract().as(WrongTokenLogoutResponseModel.class);

        String actualDetailedError = logoutResponse.detail();
        String actualCodeError = logoutResponse.code();

        assertThat(actualDetailedError).isEqualTo(LOGOUT_WRONG_TOKEN_DETAIL_ERROR);
        assertThat(actualCodeError).isEqualTo(LOGOUT_WRONG_TOKEN_CODE_ERROR);
    }

    @Test
    public void emptyTokenLogoutTest(){
        LogoutBodyModel emptyToken = new LogoutBodyModel(LOGOUT_TOKEN_EMPTY);

        EmptyTokenLogoutResponseModel logoutResponse = given(logoutRequestSpec)
                .body(emptyToken)
                .when()
                .post("/auth/logout/")
                .then()
                .spec(emptyTokenLogoutResponseSpec)
                .extract().as(EmptyTokenLogoutResponseModel.class);

        String actualDetailedError = logoutResponse.refresh().getFirst();

        assertThat(actualDetailedError).isEqualTo(LOGOUT_TOKEN_EMPTY_DETAIL_ERROR);
    }


}
