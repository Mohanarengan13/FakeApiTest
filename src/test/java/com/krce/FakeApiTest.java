package com.krce;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.hamcrest.Matchers;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.List;

public class FakeApiTest {
    @BeforeClass
    public void setup(){
        RestAssured.baseURI ="https://api.escuelajs.co/api/v1";
    }
    @Test(priority=1)
    public void testGetProduct(){
        RestAssured.given()
                .when()
                .get("/products")
                .then()
                .statusCode(200)
                .body("size()", Matchers.greaterThan(0));

    }
    @Test(priority = 2)
    public void testFilterProductsByPrice(){
        RestAssured.given()
                .queryParam("price",100)
                .when()
                .get("/products/")
                .then()
                .statusCode(200)
                .body("[0].price",Matchers.equalTo(100));
               // .body("size()", Matchers.greaterThan(0));

    }
    @Test(priority = 3)
    public void testGetCategories(){
        RestAssured.given()
                .when()
                .get("/categories")
                .then()
                .statusCode(200)
                .body("$", Matchers.instanceOf(List.class));


    }
    @Test(priority = 4)
    public void testGetCategoriesById(){
        RestAssured.given()
                .pathParam("id",1)
                .when()
                .get("/categories/{id}")
                .then()
                .statusCode(200)
                .body("id", Matchers.equalTo(1));


    }
    @Test(priority = 5)
    public void testCreateCategoriesById() {

        String randomName = "Mohan" + System.currentTimeMillis();

        String body = """
            {
              "name": "%s",
              "image": "https://placeimg.com/640/480/any"
            }
            """.formatted(randomName);

        RestAssured.given()
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .post("/categories/")
                .then()
                .log().all()
                .statusCode(201)
                .body("name", Matchers.equalTo(randomName));
    }

}

