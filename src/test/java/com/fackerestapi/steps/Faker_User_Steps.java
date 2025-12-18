package com.fackerestapi.steps;

import org.testng.Assert;

import com.fackerestapi.enpoints.Facker_UserEndpoints;
import com.fackerestapi.payloads.Facker_User_Input;

import io.cucumber.java.en.*;
import io.restassured.response.Response;

public class Faker_User_Steps {

	Facker_User_Input payload;
	Response res;

	@Given("User creates a user with id {int} , name {string} and password {string}")
	public void user_creates_a_user_with_id_name_and_password(Integer int1, String string, String string2) {
		payload = new Facker_User_Input();
		payload.setId(int1);
		payload.setUserName(string);
		payload.setPassword(string2);

		res = Facker_UserEndpoints.createUser(payload);

	}

	@Then("User should get status code {int}")
	public void user_should_get_status_code(Integer int1) {
		int statusCode = res.getStatusCode();
		System.out.println(statusCode);
		Assert.assertEquals(statusCode, int1, "Status Code mismatch!");

	}

	@Then("Response should contain username {string}")
	public void response_should_contain_username(String string) {

		Assert.assertTrue(res.getBody().asString().contains(string), "Username not found in response!");

	}

}
