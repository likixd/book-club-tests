package tests;
import models.login.EmptyUsernameLoginResponseModel;
import models.login.LoginBodyModel;
import models.login.SuccessfulLoginResponseModel;
import models.login.WrongCredentialsLoginResponseModel;
import org.junit.jupiter.api.Test;
import static io.restassured.RestAssured.given;
import static org.assertj.core.api.Assertions.assertThat;
import static specs.login.LoginSpecs.*;
import static tests.TestData.*;
//https://book-club.qa.guru/api/v1/docs/swagger/

public class LoginTests extends BaseTest{

    @Test
    public void successfulLoginTest(){
        LoginBodyModel loginData = new LoginBodyModel(LOGIN_USERNAME, LOGIN_PASSWORD);

        SuccessfulLoginResponseModel loginResponse = given(loginRequestSpec)
                .body(loginData)
                .when()
                .post("/auth/token/")
                .then()
                .spec(successfulLoginResponseSpec)
                .extract().as(SuccessfulLoginResponseModel.class);

        String actualAccess = loginResponse.access();
        String actualRefresh = loginResponse.refresh();

        assertThat(actualAccess).startsWith(LOGIN_TOKEN_PREFIX);
        assertThat(actualRefresh).startsWith(LOGIN_TOKEN_PREFIX);
        assertThat(actualAccess).isNotEqualTo(actualRefresh);
    }

    @Test
    public void wrongPasswordLoginTest(){
        LoginBodyModel loginData = new LoginBodyModel(LOGIN_USERNAME, LOGIN_WRONG_PASSWORD);

        WrongCredentialsLoginResponseModel loginResponse = given(loginRequestSpec)
                .body(loginData)
                .when()
                .post("/auth/token/")
                .then()
                .spec(wrongLoginResponseSpec)
                .extract().as(WrongCredentialsLoginResponseModel.class);

        String actualDetailedError = loginResponse.detail();

        assertThat(actualDetailedError).isEqualTo(LOGIN_WRONG_CREDENTIALS_ERROR);
    }

    // todo add negative tests
    @Test
    public void emptyUserNameLoginTest(){
        LoginBodyModel loginData = new LoginBodyModel(LOGIN_EMPTY, LOGIN_PASSWORD);

        EmptyUsernameLoginResponseModel loginResponse = given(loginRequestSpec)
                .body(loginData)
                .when()
                .post("/auth/token/")
                .then()
                .spec(emptyUsernameLoginResponseSpec)
                .extract().as(EmptyUsernameLoginResponseModel.class);

        String actualDetailedError = loginResponse.username().getFirst();

        assertThat(actualDetailedError).isEqualTo(LOGIN_EMPTY_CREDENTIAL_ERROR);
    }

//    @Test
//    public void successfulLoginTest(){
//        LoginBodyModel loginData = new LoginBodyModel(username, password);
//
//        SuccessfulLoginResponseModel loginResponse = given()
//                .log().all()
//                .contentType(JSON)
//                .body(loginData)
//                .basePath("/api/v1/")
//                .when()
//                .post("/auth/token/")
//                .then()
//                .log().all()
//                .statusCode(200)
//                .body(matchesJsonSchemaInClasspath("schemas/login/successful_login_response_schema.json"))
//                .body("access", notNullValue())
//                .body("refresh", notNullValue())
//                .extract().as(SuccessfulLoginResponseModel.class);
//
//        String expectedTokenPath = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9";
//        String actualAccess = loginResponse.access();
//        String actualRefresh = loginResponse.refresh();
//
//        assertThat(actualAccess).startsWith(expectedTokenPath);
//        assertThat(actualRefresh).startsWith(expectedTokenPath);
//        assertThat(actualAccess).isNotEqualTo(actualRefresh);
//    }
//
//    @Test
//    public void wrongPasswordLoginTest(){
//        LoginBodyModel loginData = new LoginBodyModel(username, wrongPassword);
//
//        WrongCredentialsLoginResponseModel loginReponse = given()
//                .log().all()
//                .contentType(JSON)
//                .body(loginData)
//                .basePath("/api/v1/")
//                .when()
//                .post("/auth/token/")
//                .then()
//                .log().all()
//                .statusCode(401)
//                .body(matchesJsonSchemaInClasspath(
//                        "schemas/login/wrong_credentials_login_response_schema.json"))
//                .body("detail", notNullValue())
//                .extract().as(WrongCredentialsLoginResponseModel.class);
//
//        String expectedDetailedError = "Invalid username or password.";
//        String actualDetailedError = loginReponse.detail();
//
//        assertThat(actualDetailedError).isEqualTo(expectedDetailedError);
//    }

}
