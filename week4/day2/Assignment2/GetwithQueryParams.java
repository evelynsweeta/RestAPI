package week4.day2.Assignment2;

import static io.restassured.RestAssured.authentication;
import static io.restassured.RestAssured.basePath;
import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.basic;

import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class GetwithQueryParams {
	
	@Test
	public void getIncident() {
		
		baseURI = "https://dev303254.service-now.com";
        basePath="/api/now/table";
        authentication = basic("admin", "PU$y@eV8vI5d");
        
        Map<String, String> queryparam=new HashMap<String, String>();
        queryparam.put("sysparm_fields","sys_id,short_description");
        queryparam.put("sysparm_limit","3");       

        
        Response response = RestAssured.given()
        .queryParams(queryparam)
        .log().all()
        .when()
        .get("/incident");
        System.out.println("GET Request Status Code is : " + response.getStatusCode());
        response.then().statusCode(200);
	}

}
