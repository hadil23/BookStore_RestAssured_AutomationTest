package com.testautomation.apitesting.tests;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

import org.apache.commons.io.FileUtils;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.testautomation.apitesting.pojos.Booking;
import com.testautomation.apitesting.pojos.BookingDates;
import com.testautomation.apitesting.utils.BaseTest;
import com.testautomation.apitesting.utils.FileNameConstants;

import io.restassured.RestAssured;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;

public class PostAPIRequestUsingPojos extends BaseTest {
	


	@Test
	public void createBookingUsingPojos() {
		
		BookingDates bookingdates = new BookingDates("2023-06-01", "2023-06-10");
		Booking booking =  new Booking("John", "Doe", 150, true, bookingdates);
		   try {
			 String jsonSchema =  FileUtils.readFileToString(new File(FileNameConstants.JSON_SCHEMA), StandardCharsets.UTF_8);
		
		
		try {
			ObjectMapper objectMapper = new ObjectMapper();
			 String RequestBody = objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(booking);
			 System.out.println(RequestBody);
			 //de - serialize the JSON string back to a Booking object
			 Booking bookingDetails = objectMapper.readValue(RequestBody, Booking.class);
			 System.out.println(bookingDetails.getFirstname());
			 
			 Response response =
			 RestAssured
			 .given()
			 .contentType("application/json")
			 .baseUri("https://restful-booker.herokuapp.com/booking")
			 .body(RequestBody)
			 .when()
			 .post()
			 .then()
			 .statusCode(200)
			 	.statusLine("HTTP/1.1 200 OK")
			 	.extract().response();
			 
			 int bookingId = response.path("bookingid");
			 
			 RestAssured
			 .given()
			 .contentType("application/json")
			 .baseUri("https://restful-booker.herokuapp.com/booking/" + bookingId)
			 .when()
			 .get()	
			 .then()
			 .body(JsonSchemaValidator.matchesJsonSchema(jsonSchema))
			 .statusCode(200);	 
			 
		} catch (JsonProcessingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		   } catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		
	}

}
