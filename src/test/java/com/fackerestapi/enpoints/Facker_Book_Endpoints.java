package com.fackerestapi.enpoints;

import static io.restassured.RestAssured.given;

import com.fackerestapi.payloads.Facker_Books_InputPojo;
import com.fackerestapi.utils.ConfigReader;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class Facker_Book_Endpoints {

	
	public static Response getAlltheBooksList() {

		Response res =given()
			.contentType(ContentType.JSON)
			.accept("text/plain; v=1.0")
		.when()
			.get(ConfigReader.getProperty("getBooksList_Url"));
		
		return res;
	
	}
	
	public static Response getSingleBook(int id ) {
		Response res = given()
				.contentType(ContentType.JSON)
				.accept("text/plain; v=1.0")
				.pathParam("id", id)
			.when()
				.get(ConfigReader.getProperty("getSingleBook_Url"));
		return res;
	}
	
	public static Response createNewBook(Facker_Books_InputPojo payload) {

		Response res = given()
			.contentType(ContentType.JSON)
			.accept("text/plain; v=1.0")
			.body(payload)
		.when()
			.post(ConfigReader.getProperty("createNewBook_url"));
		return res;
	}
	
	public static Response changeBook(int id,Facker_Books_InputPojo payload ) {
		
		Response res = given()
			.contentType(ContentType.JSON)
			.accept("text/plain; v=1.0")
			.pathParam("id", id)
			.body(payload)
		.when()
			.put(ConfigReader.getProperty("changeBook_url"));
		
		return res;
		
	}
	
	public static Response deleteBook(int id) {
		
		Response res = given()
			.contentType(ContentType.JSON)
			.accept("text/plain; v=1.0")
			.pathParam("id", id)
		.when()
			.delete(ConfigReader.getProperty("deleteBook_url"));
		
		return res;
		
		
		
		
	}
	
	
	
}
