package com.testautomation.apitesting.tests;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

import org.apache.commons.io.FileUtils;
import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.testautomation.apitesting.utils.FileNameConstants;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class PatchApiRequest {
	
	@Test
	public void PartialUpdatingBooking() throws IOException {
		
		 String PostAPIRequestBody = FileUtils.readFileToString(new File(FileNameConstants.POST_REQUEST_BODY), StandardCharsets.UTF_8);
		 String PutAPIRequestBody = FileUtils.readFileToString(new File(FileNameConstants.PUT_REQUEST_BODY), StandardCharsets.UTF_8);
		 String tokenRequestBody = FileUtils.readFileToString(new File(FileNameConstants.TOKEN_REQUEST_BODY), StandardCharsets.UTF_8);
		 String PatchAPIRequestBody = FileUtils.readFileToString(new File(FileNameConstants.PATCH_REQUEST_BODY), StandardCharsets.UTF_8);
			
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
	  
	     Assert.assertEquals(firstname , "Jim");
	     
	     
	     int bookingId  = response.path("bookingid");
			
	     Response tokenResponse =
		RestAssured
		.given()
		.contentType(ContentType.JSON)
		.baseUri("https://restful-booker.herokuapp.com/")
		.body(tokenRequestBody)
		.when()
		.post("auth")
		.then()
		.assertThat()
		.statusCode(200)
			.extract().response();
	     
	     String token = tokenResponse.jsonPath().getString("token");
	     System.out.println("Token: " + token);
	     
	     //Patch request to update the booking
	     
	     RestAssured 
	     .given()
	     .contentType(ContentType.JSON)
	     .baseUri("https://restful-booker.herokuapp.com/booking/" + bookingId)
	     .header("cookie", "token=" + token)
	     .body(PatchAPIRequestBody)
	     .when()
	     .patch()
	     .then()
	     .assertThat()
	     .statusCode(200)
	     .body("firstname", Matchers.equalTo("RestAssured"))
	     .body("lastname", Matchers.equalTo("JAVA"));
			     

	}

}
