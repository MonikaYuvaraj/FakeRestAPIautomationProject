package com.fackerestapi.enpoints;

import static io.restassured.RestAssured.*;

import com.fackerestapi.payloads.Facker_User_Input;
import com.fackerestapi.utils.ConfigReader;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class Facker_UserEndpoints {


	public static Response getUsersList() {

		Response res = given().contentType(ContentType.JSON).accept("text/plain; v=1.0").when()
				.get(ConfigReader.getProperty("getUsersList_URL"));

		// System.out.println("Response: " + res.asString());

		return res;

	}

	public static Response getUserById(int id) {

		Response res = given().contentType(ContentType.JSON).accept("text/plain; v=1.0").pathParam("id", id)

				.when().get(ConfigReader.getProperty("getUser_URL"));

		return res;

	}

	public static Response createUser(Facker_User_Input payload) {

		Response res = given().contentType(ContentType.JSON).accept("text/plain; v=1.0").body(payload).when()
				.post(ConfigReader.getProperty("postUser_URL"));

		return res;

	}

	public static Response getSingleUserById(int id) {

		Response res = given().contentType(ContentType.JSON).accept("text/plain; v=1.0").pathParam("id", id).when()
				.get(ConfigReader.getProperty("getUser_URL"));

		return res;

	}

	public Response updateUser(int id, Facker_User_Input payload) {

		Response res = given().contentType(ContentType.JSON).accept("text/plain; v=1.0").pathParam("id", id).body(payload).when()
				.put(ConfigReader.getProperty("updateUser_URL"));

		return res;

	}

	public Response deleteUser(int id) {
		Response res = given().header("Content-Type", "application/json").header("Accept", "text/plain; v=1.0").pathParam("id", id).when()
				.delete(ConfigReader.getProperty("deleteUser_URL"));

		return res;

	}

}
