package tests;
import models.registration.*;
import net.datafaker.Faker;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static specs.registration.RegistrationSpecs.*;
import static tests.TestData.*;
//https://book-club.qa.guru/api/v1/docs/swagger/

public class RegistrationTests extends BaseTest{
    String username;
    String password;

    @BeforeEach
    public void prepareTestData(){
        Faker faker = new Faker();
        username = faker.name().firstName();
        password = faker.name().maleFirstName();
    }


    @Test
    public void successfulRegistrationTest(){
        RegistrationBodyModel registrationData = new RegistrationBodyModel(username, password);

        SuccessfulRegistrationResponseModel registrationResponse = given(registrationRequestSpec)
                .body(registrationData)
                .when()
                .post("/users/register/")
                .then()
                .spec(successfulRegistrationResponseSpec)
                .extract().as(SuccessfulRegistrationResponseModel.class);

        assertThat(registrationResponse.username()).isEqualTo(username);
        assertThat(registrationResponse.id()).isGreaterThan(0);
        assertThat(registrationResponse.firstName()).isEqualTo("");
        assertThat(registrationResponse.lastName()).isEqualTo("");
        assertThat(registrationResponse.email()).isEqualTo("");

        assertThat(registrationResponse.remoteAddr()).matches(REGISTRATION_IP_REGEXP);
    }

    @Test
    public void existingUserWrongRegistrationTest(){
        RegistrationBodyModel registrationData = new RegistrationBodyModel(username, password);

        SuccessfulRegistrationResponseModel firstRegistrationResponse = given(registrationRequestSpec)
                .body(registrationData)
                .when()
                .post("/users/register/")
                .then()
                .spec(successfulRegistrationResponseSpec)
                .extract().as(SuccessfulRegistrationResponseModel.class);

        assertThat(firstRegistrationResponse.username()).isEqualTo(username);

        ExistingUserResponseModel secondRegistrationResponse = given(registrationRequestSpec)
                .body(registrationData)
                .when()
                .post("/users/register/")
                .then()
                .spec(existingUserWrongResponseSpec)
                .extract().as(ExistingUserResponseModel.class);

        String actualError = secondRegistrationResponse.username().getFirst();
        assertThat(actualError).isEqualTo(REGISTRATION_EXISTING_USER_ERROR);
    }

    // todo add negative tests
    @Test
    public void emptyUserNameRegistrationTest(){
        RegistrationBodyModel registrationData = new RegistrationBodyModel(LOGIN_EMPTY, LOGIN_PASSWORD);

        EmptyUsernameRegistrationResponseModel emptyUsernameResponse = given(registrationRequestSpec)
                .body(registrationData)
                .when()
                .post("/users/register/")
                .then()
                .spec(emptyUsernameRegistrationResponseSpec)
                .extract().as(EmptyUsernameRegistrationResponseModel.class);

        String actualDetailedError = emptyUsernameResponse.username().getFirst();

        Assertions.assertThat(actualDetailedError).isEqualTo(LOGIN_EMPTY_CREDENTIAL_ERROR);
    }

    @Test
    public void longUserNameRegistrationTest(){
        RegistrationBodyModel registrationData = new RegistrationBodyModel(LOGIN_LONG_USERNAME, LOGIN_PASSWORD);

        LongUsernameRegistrationResponseModel longUsernameResponse = given(registrationRequestSpec)
                .body(registrationData)
                .when()
                .post("/users/register/")
                .then()
                .spec(longUsernameRegistrationResponseSpec)
                .extract().as(LongUsernameRegistrationResponseModel.class);

        String actualDetailedError = longUsernameResponse.username().getFirst();

        Assertions.assertThat(actualDetailedError).isEqualTo(REGISTRATION_LONG_USER_ERROR);
    }


}
