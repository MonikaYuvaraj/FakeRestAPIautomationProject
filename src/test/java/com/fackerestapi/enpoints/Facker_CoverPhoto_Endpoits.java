package com.fackerestapi.enpoints;

import static io.restassured.RestAssured.*;

import com.fackerestapi.payloads.Facker_CoverPhoto_Input_Pojo;
import com.fackerestapi.utils.ConfigReader;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class Facker_CoverPhoto_Endpoits {

	public static Response getAllCoverPhotos() {
		
		Response res = given()
			.contentType(ContentType.JSON)
			.accept("text/plain; v=1.0")
		.when()
			.get(ConfigReader.getProperty("getCoverPhotosList_URL"));
		
		return res;
		
	}
	
	public static  Response getSingleCoverPhoto(int id) {
		 Response res = given()
			.contentType(ContentType.JSON)
			.accept("text/plain; v=1.0")
			.pathParam("id", id)
		.when()
			.get(ConfigReader.getProperty("getCoverPhotos_URL"));
		 return res;

	}
	
	public static Response createCoverPhoto(Facker_CoverPhoto_Input_Pojo payload) {

		Response res = given()
			.contentType(ContentType.JSON)
			.accept("text/plain; v=1.0")
			.body(payload)
		.when()
			.post(ConfigReader.getProperty("createCoverPhotos_URL"));
		return res;
	}
	
	public static Response updateCoverPhoto(int id, Facker_CoverPhoto_Input_Pojo payload ) {
		Response res = given()
			.contentType(ContentType.JSON)
			.accept("text/plain; v=1.0")
			.pathParam("id", id)
			.body(payload)
		.when()
			.put(ConfigReader.getProperty("updateCoverPhotos_URL"));
		return res;
		
	}
	
	public static Response deleteCoverPhoto(int id) {
		
		Response res = given()
			.contentType(ContentType.JSON)
			.accept("text/plain; v=1.0")
			.pathParam("id", id)
		.when()
			.delete(ConfigReader.getProperty("deleteCoverPhotos_URL"));
		
		return res;

	}
	
	
	
}
