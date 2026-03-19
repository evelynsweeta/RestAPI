package week4.day1.Assignment2.chaining;

import static io.restassured.RestAssured.basic;

import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.BeforeClass;

import io.restassured.RestAssured;

public class BaseClass {
	protected static String sys_id;
	protected static Map<String,String> PathParams = new HashMap<String, String>();
	@BeforeClass
	public void baseClassData() {
		RestAssured.baseURI="https://dev303254.service-now.com";
		RestAssured.basePath="/api/now/table";
		RestAssured.authentication=basic("admin", "PU$y@eV8vI5d");
		PathParams.put("tName", "incident");

	}
}
