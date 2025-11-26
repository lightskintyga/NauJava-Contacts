package ru.ivanov.NauJava.rest;

import io.restassured.filter.cookie.CookieFilter;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.*;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

import static io.restassured.RestAssured.*;
import static io.restassured.specification.ProxySpecification.port;
import static org.hamcrest.Matchers.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class ContactRestControllerIT {

    @LocalServerPort
    int port;

    private CookieFilter cookieFilter;

    @BeforeEach
    void setUp() {
        baseURI = "http://localhost";
        port(port);
        cookieFilter = new CookieFilter();
        given()
                .filter(cookieFilter)
                .contentType("application/x-www-form-urlencoded")
                .formParam("username", "admin")
                .formParam("password", "admin")
                .when()
                .post("/login")
                .then()
                .statusCode(anyOf(is(200), is(302))); // 302 on success redirect or 200 in some setups
    }

    @Test
    void searchByName_shouldReturnContacts() {
        given()
                .filter(cookieFilter)
                .accept(ContentType.JSON)
                .queryParam("firstName", "John")
                .queryParam("lastName", "Doe")
                .when()
                .get("/api/contacts/search")
                .then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("$", not(empty()));
    }

    @Test
    void byCompany_shouldReturnContacts() {
        given()
                .filter(cookieFilter)
                .accept(ContentType.JSON)
                .queryParam("companyName", "Google LLC")
                .when()
                .get("/api/contacts/by-company")
                .then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("$", not(empty()));
    }

    @Test
    void unauthorizedAccess_shouldRedirectToLogin() {
        when()
                .get("/api/contacts/search?firstName=John&lastName=Doe")
                .then()
                .statusCode(anyOf(is(401), is(302), is(403))); // depending on security config: 302 redirect to /login or 401/403
    }
}
