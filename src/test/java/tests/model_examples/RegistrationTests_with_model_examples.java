package tests.model_examples;
import models.registration.models_examples.lombok.RegistrationBodyModelLombok;
import models.registration.models_examples.lombok.RegistrationResponseModelLombok;
import models.registration.models_examples.pojo.RegistrationBodyModelPojo;
import models.registration.models_examples.pojo.RegistrationResponseModelPojo;
import models.registration.models_examples.records.ExistingUser400ResponseModelRecords;
import models.registration.models_examples.records.RegistrationBodyModelRecords;
import models.registration.models_examples.records.RegistrationResponseModelRecords;
import net.datafaker.Faker;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static io.restassured.http.ContentType.JSON;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.notNullValue;
import static org.junit.jupiter.api.Assertions.assertEquals;
//https://book-club.qa.guru/api/v1/docs/swagger/

public class RegistrationTests_with_model_examples {
    String username;
    String password;

    @BeforeEach
    public void prepareTestData(){
        Faker faker = new Faker();
        username = faker.name().firstName();
        password = faker.name().maleFirstName();
    }

    @Test
    @Disabled
    public void successfulRegistrationTest(){

        String data = "{\"username\":\"" + username + "\", \"password\": \"" + password + "\"}";

        given()
                .log().all()
                .contentType(JSON)
                .body(data)
                .when()
                .post("https://book-club.qa.guru/api/v1/users/register/")
                .then()
                .log().all()
                .statusCode(201)
                .body("username", is(username))
                .body("id", notNullValue());
    }

    @Test
    @Disabled
    public void successfulRegistrationTest_with_records(){
        RegistrationBodyModelRecords data = new RegistrationBodyModelRecords(username, password);

        RegistrationResponseModelRecords registrationResponse = given()
                .log().all()
                .contentType(JSON)
                .body(data)
                .when()
                .post("https://book-club.qa.guru/api/v1/users/register/")
                .then()
                .log().all()
                .statusCode(201)
                .extract()
                .as(RegistrationResponseModelRecords.class);

        assertEquals(username, registrationResponse.username());
    }

    @Test
    @Disabled
    public void successfulRegistrationTest_with_lombok(){

        RegistrationBodyModelLombok data = new RegistrationBodyModelLombok();
        data.setUsername(username);
        data.setPassword(password);

        // с конструктором
//        RegistrationBodyModelLombok data = new RegistrationBodyModelLombok(username, password);

        RegistrationResponseModelLombok registrationResponse = given()
                .log().all()
                .contentType(JSON)
                .body(data)
                .when()
                .post("https://book-club.qa.guru/api/v1/users/register/")
                .then()
                .log().all()
                .statusCode(201)
                .extract()
                .as(RegistrationResponseModelLombok.class);

        assertEquals(username, registrationResponse.getUsername());
    }

    @Test
    @Disabled
    public void successfulRegistrationTest_with_pojo(){

        RegistrationBodyModelPojo data = new RegistrationBodyModelPojo();
        data.setUsername(username);
        data.setPassword(password);

//        с конструктором
//        RegistrationBodyModelPojo data = new RegistrationBodyModelPojo(username, password);

        RegistrationResponseModelPojo registrationResponse = given()
                .log().all()
                .contentType(JSON)
                .body(data)
                .when()
                .post("https://book-club.qa.guru/api/v1/users/register/")
                .then()
                .log().all()
                .statusCode(201)
                .extract()
                .as(RegistrationResponseModelPojo.class);

        assertEquals(username, registrationResponse.getUsername());
    }

    @Test
    @Disabled
    public void successfulRegistrationTest_badPractice(){
        String data = "{\"username\":\"" + username + "\", \"password\": \"" + password + "\"}";

        given()
                .log().all()
                .contentType(JSON)
                .body(data)
                .when()
                .post("https://book-club.qa.guru/api/v1/users/register/")
                .then()
                .log().all()
                .statusCode(201)
                .body("username", is(username))
                .body("id", notNullValue());
    }

    @Test
    @Disabled
    public void existingUser400Test(){
        RegistrationBodyModelRecords data = new RegistrationBodyModelRecords(username, password);

        given()
                .log().all()
                .contentType(JSON)
                .body(data)
                .when()
                .post("https://book-club.qa.guru/api/v1/users/register/")
                .then()
                .log().all()
                .statusCode(201)
                .body("username", is(username))
                .body("id", notNullValue());

        ExistingUser400ResponseModelRecords response =
        given()
                .log().all()
                .contentType(JSON)
                .body(data)
                .when()
                .post("https://book-club.qa.guru/api/v1/users/register/")
                .then()
                .log().all()
                .statusCode(400)
                .extract()
                .as(ExistingUser400ResponseModelRecords.class);

        String expectedError = "A user with that username already exists.";
        assertEquals(expectedError, response.username().get(0));
        assertEquals(expectedError, response.username().getFirst());
    }

    @Test
    @Disabled
    public void invalidUsername400Test(){
        String data = "{\"username\":\"" + username + "\", \"password\": \"" + password + "\"}";

        given()
                .log().all()
                .contentType(JSON)
                .body(data)
                .when()
                .post("https://book-club.qa.guru/api/v1/users/register/")
                .then()
                .log().all()
                .statusCode(201)
                .body("username", is(username))
                .body("id", notNullValue());
    }

    @Test
    @Disabled
    public void unsupportedMediaType415Test(){
        String data = "{\"username\":\"" + username + "\", \"password\": \"" + password + "\"}";

        given()
                .log().all()
                .body(data)
                .when()
                .post("https://book-club.qa.guru/api/v1/users/register/")
                .then()
                .log().all()
                .statusCode(201)
                .body("username", is(username))
                .body("id", notNullValue());
    }

    @Test
    @Disabled
    public void negativeRegistration500Test(){
        String data = "{\"username\":\"" + username + "\", \"password\": \"" + password + "\"}";

        given()
                .body(data)
                .when()
                .post("https://book-club.qa.guru/api/v1/users/register")
                .then()
                .statusCode(201)
                .body("username", is(username))
                .body("id", notNullValue());
    }

}
