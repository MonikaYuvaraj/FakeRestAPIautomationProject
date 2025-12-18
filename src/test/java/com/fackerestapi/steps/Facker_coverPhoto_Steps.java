package com.fackerestapi.steps;

import static org.testng.Assert.assertEquals;

import com.fackerestapi.enpoints.Facker_CoverPhoto_Endpoits;
import com.fackerestapi.payloads.Facker_CoverPhoto_Input_Pojo;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.restassured.response.Response;

public class Facker_coverPhoto_Steps {

	Facker_CoverPhoto_Input_Pojo payload;
	static Response res;

	@Given("User creates a cover photo with id {int}, idBook {int} and url {string}")
	public void user_creates_a_cover_photo_with_id_id_book_and_url(Integer id, Integer idBook, String url) {
		payload = new Facker_CoverPhoto_Input_Pojo();
		payload.setId(id);
		payload.setIdBook(idBook);
		payload.setUrl(url);

		res = Facker_CoverPhoto_Endpoits.createCoverPhoto(payload);

	}

	@Then("User should receive status code {int}")
	public void user_should_receive_status_code(Integer expectedCode) {
		
		int statusCode = res.getStatusCode();
		System.out.println(statusCode);
		assertEquals(statusCode, expectedCode, "Status Code mismatch!");

	}

	@Then("CoverPhoto response should contain idBook {int}")
	public void cover_photo_response_should_contain_id_book(Integer expectedIdBook) {
		int actualIDBook = res.jsonPath().getInt("idBook");
		assertEquals(actualIDBook, expectedIdBook);

	}

	@Given("User retrieves the cover photo with id {int}")
	public void user_retrieves_the_cover_photo_with_id(Integer id) {

		res = Facker_CoverPhoto_Endpoits.getSingleCoverPhoto(id);
		String asString = res.asString();
		System.out.println(asString);
	}

	@Then("Response should contain cover photo id {int}")
	public void response_should_contain_cover_photo_id(Integer id) {
		int actualId = res.jsonPath().getInt("id");
		assertEquals(actualId, id.intValue(), "ID mismatch!");
	}

	

	@Given("User updates the cover photo with id {int} to have bid {int} idBook {int} and url {string}")
	public void user_updates_the_cover_photo_with_id_to_have_bid_id_book_and_url(Integer id, Integer bid, Integer idBook, String url) {
		payload = new Facker_CoverPhoto_Input_Pojo();
		payload.setId(bid);
		payload.setIdBook(idBook);
		payload.setUrl(url);

		res = Facker_CoverPhoto_Endpoits.updateCoverPhoto(id, payload);

	}
	
	@Given("User deletes the cover photo with id {int}")
	public void user_deletes_the_cover_photo_with_id(Integer id) {

		res = Facker_CoverPhoto_Endpoits.deleteCoverPhoto(id);

	}

}
