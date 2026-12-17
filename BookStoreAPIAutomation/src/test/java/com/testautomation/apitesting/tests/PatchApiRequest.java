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

public class PatchApiRequest  extends BaseTest {
	
	@Test
	public void PartialUpdatingBooking() throws IOException {
		
		 String PatchAPIRequestBody = FileUtils.readFileToString(new File(FileNameConstants.PATCH_REQUEST_BODY), StandardCharsets.UTF_8);
			     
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
