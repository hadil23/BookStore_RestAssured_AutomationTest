package com.testautomation.apitesting.tests;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class GetAPIRequest {

    @Test
    public void getAllBookings() {

        RestAssured
            .given()
            .contentType(ContentType.JSON)
            .baseUri(("https://restful-booker.herokuapp.com/booking"))
            .when()
                .get()
            .then()
                .log().all()
                .statusCode(200);
    }
}