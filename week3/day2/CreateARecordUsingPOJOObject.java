package week3.day2;

import org.hamcrest.Matchers;

import static io.restassured.RestAssured.*;
import io.restassured.http.ContentType;

public class CreateARecordUsingPOJOObject {
		
	public static void main(String[] args) {
		CreateIncidentPojo createIncidentPojo=new CreateIncidentPojo();
		createIncidentPojo.setShort_description("RESTAPIFEB2026");
		createIncidentPojo.setDescription("Update the record based on the POST method");
		createIncidentPojo.setCategory("hardware");
		
		given()
        .baseUri("https://dev303254.service-now.com")
        .basePath("/api/now/table")
        .pathParam("tName", "incident")
        .auth()
        .basic("admin", "PU$y@eV8vI5d")
        .contentType(ContentType.JSON)
        .log().all()
        .when()
        .body(createIncidentPojo)
        .post("/{tName}")
        .then()
        .log().all()
        .assertThat()
        .statusCode(201)
        .statusLine(Matchers.containsString("Created"))
        .contentType(ContentType.JSON);
	}

	}

