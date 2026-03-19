package week4.day1.Assignment1;

import static io.restassured.RestAssured.authentication;
import static io.restassured.RestAssured.basePath;
import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.basic;

import  org.hamcrest.Matchers;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class AssertDeleteResponse {
	
	private static final String BASEURI="https://dev303254.service-now.com";
	private static final String BASEPATH="/api/now/table";
	private static final String USERNAME="admin";
	private static final String PASSWORD="PU$y@eV8vI5d";
	private static final String sysid="5d77b8da47410200e90d87e8dee49040";
	
	@BeforeClass
	public void basicSetup() {
		    baseURI=BASEURI;
			basePath=BASEPATH;
			authentication=basic(USERNAME, PASSWORD);
	}
	@Test
	public void deleteChangeRequest() {
		Response response = given()
		.pathParam("CR", "change_request")
		.pathParam("SYSID", sysid)
		.log().all()
		.when()
		.delete("/{CR}/{SYSID}");
		
		Assert.assertEquals(response.getStatusCode(), 204);
		Assert.assertEquals(response.getStatusLine(), "HTTP/1.1 204 No Content", 
				"Status line should be 'HTTP/1.1 204 No Content' ");
		Assert.assertTrue(response.getTime()<500L,"Response time should be less than 500ms");
	}
		
	}


