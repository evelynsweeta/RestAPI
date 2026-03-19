package week4.day2.Assignment2;


import static io.restassured.RestAssured.basePath;
import static io.restassured.RestAssured.baseURI;

import static org.hamcrest.Matchers.*;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import week3.day2.pojos.UpdateIncident;

public class IncidentManagement {
	
	@Test
	public void updateincident() {
		baseURI = "https://dev303254.service-now.com";
        basePath="/api/now/table";
        String sysid="1c741bd70b2322007518478d83673af3";//1c832706732023002728660c4cf6a7b9
        UpdateIncident ui=new UpdateIncident();
        ui.setShortDescription("Updated SD");
        
        Response resp = RestAssured.given()
        .auth()
        .basic("admin", "PU$y@eV8vI5d")
        .header("Content-Type", "application/json")
        .pathParam("tName", "incident")
        .pathParam("sysid", sysid)
        .log().all()
        .body(ui)
        .when()
        .put("/{tName}/{sysid}");
        
        
        System.out.println("PUT Request Status Code is" +resp.getStatusCode());
        resp.then()
        .statusCode(200)
        .body("result.short_description",equalTo(ui.getShortDescription()));
	}
	@Test(dependsOnMethods = "updateincident")
	public void deleteincident() {
		baseURI = "https://dev303254.service-now.com";
        basePath="/api/now/table";
        String sysid="1c741bd70b2322007518478d83673af3";//1c832706732023002728660c4cf6a7b9
        
        Response resp = RestAssured.given()
        .auth()
        .basic("admin", "PU$y@eV8vI5d")
        .pathParam("tName", "incident")
        .pathParam("sysid", sysid)
        .log().all()
        .when()
        .delete("/{tName}/{sysid}");
        
        
        System.out.println("DELETE Request Status Code is" +resp.getStatusCode());
        resp.then()
        .statusCode(204);
	}

}
