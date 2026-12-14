package com.testautomation.apitesting.tests;
import io.restassured.response.Response;

import static org.testng.Assert.assertEquals;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

import org.apache.commons.io.FileUtils;
import org.hamcrest.Matchers;
import org.json.JSONArray;
import org.testng.Assert;
import org.testng.annotations.Test;


import com.testautomation.apitesting.utils.FileNameConstants;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;

public class PostAPIRequestUsingFile  {
	
	@Test
	public void createBookingUsingFile() throws IOException {
		
	 String PostAPIRequestBody = FileUtils.readFileToString(new File(FileNameConstants.POST_REQUEST_BODY), StandardCharsets.UTF_8);
		
		// Implement the logic to create a booking using a POST request with payload from file
		// We will use RestAssured to send a POST request with the necessary payload and validate the response
		
		
		//prepare the payload for creating a booking
	 Response response =
				RestAssured
					.given()
					.contentType(ContentType.JSON)
					.baseUri("https://restful-booker.herokuapp.com/booking")
					.body(PostAPIRequestBody)
					.when()
						.post()
					.then()
						//.log().ifValidationFails()
						.statusCode(200)
						.extract().
						response();
	 String firstname = response.jsonPath().getString("booking.firstname");
	 String chekinIn  = response.jsonPath().getString("booking.bookingdates.checkin");
	 String checkout = response.jsonPath().getString("booking.bookingdates.checkout");
  
     Assert.assertEquals(firstname , "Jim");
     Assert.assertEquals(chekinIn , "2018-01-01");
     Assert.assertEquals(checkout , "2019-01-01");
     
     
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
		.body("firstname", Matchers.equalTo(firstname))
		.statusCode(200);

}
	
}

