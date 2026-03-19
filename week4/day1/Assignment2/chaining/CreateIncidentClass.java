package week4.day1.Assignment2.chaining;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.emptyOrNullString;
import static org.hamcrest.Matchers.not;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import io.restassured.http.ContentType;

public class CreateIncidentClass extends BaseClass {
 @Test
 public void createIncident() {
	 sys_id=given()
	 .pathParams(PathParams)
	 .contentType(ContentType.JSON)
	 .log().all()
	 .when()
	 .post("/{tName}")
	 .then()
	 .log().all()
     .assertThat()
     .statusCode(201)
     .statusLine(containsString("Created"))
     .contentType(ContentType.JSON)
     .body("result.sys_id",not(emptyOrNullString()))
     .extract()
     .jsonPath()
     .getString("result.sys_id");
		PathParams.put("sys_id", sys_id);
		
	 
 }
}
