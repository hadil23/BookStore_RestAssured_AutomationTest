package com.testautomation.apitesting.tests;

import org.testng.annotations.Test;

import com.fasterxml.jackson.databind.node.JsonNodeType;
import com.testautomation.apitesting.utils.BaseTest;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import org.hamcrest.Matchers;
import org.json.JSONObject;
import com.github.javafaker.Faker;

public class PostAPIRequest extends BaseTest {

	@Test
	public void createBooking() {
		
		
		// Implement the logic to create a booking using a POST request
		// We will use RestAssured to send a POST request with the necessary payload and validate the response
		
		//prepare the payload for creating a booking
		
		JSONObject booking = new JSONObject();
		JSONObject bookingDates = new JSONObject();
		 Faker faker = new Faker();
		 String firstName = faker.name().firstName();
		booking.put("firstname",firstName);
		booking.put("lastname", "Brown");
		booking.put("totalprice", 111);
		booking.put("depositpaid", true);
		booking.put("additionalneeds", "Breakfast");
		booking.put("bookingdates", bookingDates);
	
		bookingDates.put("checkin", "2023-01-01");
		bookingDates.put("checkout", "2023-01-02");
		
		
		Response response =
		RestAssured
			.given()
			.contentType(ContentType.JSON)
			.baseUri("https://restful-booker.herokuapp.com/booking")
			.body(booking.toString())
			.when()
				.post()
			.then()
				//.log().ifValidationFails()
				.statusCode(200)
				.statusLine("HTTP/1.1 200 OK")
				.header("Content-Type", "application/json; charset=utf-8")
				.body("booking.firstname",Matchers.equalTo(firstName))
				.body("booking.totalprice",Matchers.equalTo(111))
				.body("booking.bookingdates.checkin",Matchers.equalTo("2023-01-01"))
				.body("booking.bookingdates.checkout",Matchers.equalTo("2023-01-02"))
				.extract().response();
		
				int bookingId  = response.path("bookingid");
				
				RestAssured
				.given()
				.contentType(ContentType.JSON)
				.baseUri("https://restful-booker.herokuapp.com/booking")
				.pathParam("id", bookingId)
				.when()
				.get("/{id}")
				.then()
				.log().all()
				.body("firstname", Matchers.equalTo(firstName))
				.body("lastname", Matchers.equalTo("Brown"))
				.statusCode(200);
		
		
			
	}
}
