package com.testautomation.apitesting.tests;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

import org.apache.commons.io.FileUtils;
import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.testautomation.apitesting.utils.BaseTest;
import com.testautomation.apitesting.utils.FileNameConstants;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class deleteAPIRequest  extends BaseTest {
	
	@Test
	public void DeleteBooking() throws IOException {
					     
	//delete request to delete the booking
	RestAssured
	.given()
	.contentType(ContentType.JSON)
	.baseUri("https://restful-booker.herokuapp.com/booking/" + bookingId)
	.header("cookie", "token=" + token)
	.when()
	.delete()
	.then()
	.assertThat()
	.statusCode(201);
	
	}
	
}
