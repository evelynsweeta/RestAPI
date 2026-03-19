package week4.day2.Assignment1;

import static io.restassured.RestAssured.*;

import org.testng.Assert;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import week3.day2.pojos.CreateChangeRequestPojo;

public class CreateChangeRequest {
	
	public static void main(String[] args) {
        baseURI = "https://dev303254.service-now.com";
        basePath="/api/now/table";
        authentication = basic("admin", "PU$y@eV8vI5d");
        
        // Create a new change request
        createChangeRequest();
    }

    public static void createChangeRequest() {
    	CreateChangeRequestPojo cr=new CreateChangeRequestPojo();
    	cr.setShortDescription("NEW SD");
    	cr.setDescription("NEW DESCRIPTION");

        // Sending POST request to create change request
         Response response = given()
                .contentType(ContentType.JSON)
                .log().all()
                .when()
                .body(cr)
                .post("/change_request");

        // Print response to console
        System.out.println("Create Change Request Response: ");
        response.prettyPrint();
        
        Assert.assertEquals(response.jsonPath().getString("result.short_description"), cr.getShortDescription());
        Assert.assertEquals(response.jsonPath().getString("result.description"), cr.getDescription());
        Assert.assertEquals(response.statusCode(), 201);

    }
}
