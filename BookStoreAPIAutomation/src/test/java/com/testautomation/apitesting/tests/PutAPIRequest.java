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

public class PutAPIRequest extends BaseTest {
	
	
	@Test
	
	public void updateBooking() throws IOException {
		
		 String PutAPIRequestBody = FileUtils.readFileToString(new File(FileNameConstants.PUT_REQUEST_BODY), StandardCharsets.UTF_8);
	     RestAssured 
	     .given()
	     .accept("application/json")
	     .contentType(ContentType.JSON)
	     .baseUri("https://restful-booker.herokuapp.com/booking/" + bookingId)
	     .header("cookie", "token=" + token)
	     .body(PutAPIRequestBody)
	     .when()
	     .put()
	     .then()
	     .assertThat()
	     .statusCode(200)
	     .body("firstname", Matchers.equalTo("Specflow"));
			     

	}
		

}
