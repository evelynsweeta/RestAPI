package week4.day1.Assignment2.chaining;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.containsString;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class UpdateIncident extends BaseClass {
		 week3.day2.pojos.UpdateIncident updInc=new week3.day2.pojos.UpdateIncident();
		 
		 @Test(dependsOnMethods = "chaining.CreateIncidentClass.createIncident")
		 public void updateIncident() {
			updInc.setShortDescription("NEW SHORT DESCRIPTION");
			 given()
			 .pathParams(PathParams)
			 .contentType(ContentType.JSON)
			 .log().all()
			 .when()
			 .body(updInc)
			 .put("/{tName}/{sys_id}")
			 .then()
			 .log().all()
		     .assertThat()
		     .statusCode(200)
		     .statusLine(containsString("OK"));
			 
		 }
		}


