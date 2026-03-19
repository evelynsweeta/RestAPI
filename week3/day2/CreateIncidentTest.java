package week3.day2;

import static io.restassured.RestAssured.given;

import org.hamcrest.Matchers;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class CreateIncidentTest {
    
	@DataProvider
	public String[][] createRecord() {
		return new String[][]{
			{"RESTA1","Description of RESTA1","hardware"},
			{"RESTA2","Description of RESTA2","software"},
			{"RESTA3","Description of RESTA3","inquiry"}
		};
	}
	@Test(dataProvider = "createRecord")
	public void CreateRecordTest1 (String SD,String Des,String Category){
		CreateIncidentPojo createIncidentPojo=new CreateIncidentPojo();
		createIncidentPojo.setShort_description(SD);
		createIncidentPojo.setDescription(Des);
		createIncidentPojo.setCategory(Category);
		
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
        .contentType(ContentType.JSON)
		.body("result.short_description",Matchers.equalTo(createIncidentPojo.getShortDescription()))
		.body("result.description",Matchers.equalTo(createIncidentPojo.getDescription()))
		.body("result.category",Matchers.equalTo(createIncidentPojo.getCategory()));
	}

	}


