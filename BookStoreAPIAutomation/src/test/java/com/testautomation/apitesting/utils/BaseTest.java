package com.testautomation.apitesting.utils;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

import org.apache.commons.io.FileUtils;
import org.testng.annotations.BeforeMethod;

import io.restassured.response.Response; 

public class BaseTest {
	
	 protected int bookingId;
	    protected String token;
	
	@BeforeMethod
	public void SetUp() throws IOException {
	
		RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
		
		 String PostAPIRequestBody = FileUtils.readFileToString(new File(FileNameConstants.POST_REQUEST_BODY), StandardCharsets.UTF_8);
		 String tokenRequestBody = FileUtils.readFileToString(new File(FileNameConstants.TOKEN_REQUEST_BODY), StandardCharsets.UTF_8);
		 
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
		    bookingId = response.path("bookingid");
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
				     
				      token = tokenResponse.jsonPath().getString("token");
		 
		 
	}

}
