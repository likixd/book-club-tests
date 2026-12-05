package tests;

import io.restassured.http.ContentType;
import models.pojo.RegistrationBodyModelPojo;
import models.pojo.RegistrationResponseModelPojo;
import net.datafaker.Faker;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static io.restassured.http.ContentType.JSON;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.notNullValue;
import static org.junit.jupiter.api.Assertions.assertEquals;
//https://book-club.qa.guru/api/v1/docs/swagger/

public class RegistrationTests {

    @Test
    public void successfulRegistrationTest(){

        Faker faker = new Faker();
        String username = faker.name().firstName();
        String password = faker.name().maleFirstName();

        System.out.println(username + " passik: "+  password);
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
    public void successfulRegistrationTest_with_pojo(){
        Faker faker = new Faker();
        String username = faker.name().firstName();
        String password = faker.name().maleFirstName();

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
    public void successfulRegistrationTest_badPractice(){

        Faker faker = new Faker();
        String username = faker.name().firstName();
        String password = faker.name().maleFirstName();

        System.out.println(username + " passik: "+  password);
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
    public void existingUser400Test(){

        Faker faker = new Faker();
        String username = faker.name().firstName();
        String password = faker.name().maleFirstName();

        System.out.println(username + " passik: "+  password);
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

        given()
                .log().all()
                .contentType(JSON)
                .body(data)
                .when()
                .post("https://book-club.qa.guru/api/v1/users/register/")
                .then()
                .log().all()
                .statusCode(400)
                .body("username[0]", is( "A user with that username already exists."));
    }

    @Test
    public void invalidUsername400Test(){

        Faker faker = new Faker();
        String username = faker.name().fullName();
        String password = faker.name().maleFirstName();

        System.out.println(username + " passik: "+  password);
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
    public void unsupportedMediaType415Test(){

        //https://book-club.qa.guru/api/v1/docs/swagger/

        Faker faker = new Faker();
        String username = faker.name().fullName();
        String password = faker.name().maleFirstName();

        System.out.println(username + " passik: "+  password);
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
    public void negativeRegistration500Test(){
        Faker faker = new Faker();
        String username = faker.name().fullName();
        String password = faker.name().maleFirstName();

        System.out.println(username + " passik: "+  password);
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
