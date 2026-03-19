package week4.day1.Assignment2.chaining;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.containsString;

import org.testng.annotations.Test;

public class DeleteIncident extends BaseClass {
 
	@Test(dependsOnMethods = "chaining.UpdateIncident.updateIncident")
	 public void deleteIncident() {
		 given()
		 .pathParams(PathParams)
		 .log().all()
		 .when()
		 .delete("/{tName}/{sys_id}")
		 .then()
		 .log().all()
	     .assertThat()
	     .statusCode(204)
	     .statusLine(containsString("No Content"));
		 
	 }
	}
