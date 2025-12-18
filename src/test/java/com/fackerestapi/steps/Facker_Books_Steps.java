package com.fackerestapi.steps;

import static org.testng.Assert.assertEquals;

import com.fackerestapi.enpoints.Facker_Book_Endpoints;
import com.fackerestapi.payloads.Facker_Books_InputPojo;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.restassured.response.Response;

public class Facker_Books_Steps extends Facker_Book_Endpoints {

	Facker_Books_InputPojo payload;
	Response res;
	int statusCode;

	@Given("get all the booksDetails")
	public void get_all_the_books_details() {
		res = getAlltheBooksList();
	}

	@Then("should recieve the response")
	public void should_recieve_the_response() {
		statusCode = res.getStatusCode();
		}


	@Given("user retrives the Book with id {int}")
	public void user_retrives_the_book_with_id(Integer id) {
		res = getSingleBook(id);
	}

	@Then("Response should contain book id {int}")
	public void response_should_contain_book_id(Integer id) {
		int actualId = res.jsonPath().getInt("id");
		assertEquals( actualId,id.intValue(), "Book ID mismatch!");
	}

	@Given("user add new book with id {int}, title {string}, description {string}, pageCount {int}, excerpt {string}, publishDate {string}")
	public void user_add_new_book_with_id_title_description_page_count_excerpt_publish_date(Integer id, String title,
			String description, Integer pageCount, String excerpt, String publishDate) {
		payload = new Facker_Books_InputPojo();

		payload.setId(id);
		payload.setTitle(title);
		payload.setDescription(description);
		payload.setPageCount(pageCount);
		payload.setExcerpt(excerpt);
		payload.setPublishDate(publishDate);

		res = createNewBook(payload);

	}

	@Then("new book response should contains title {string},description {string} and pageCount {int}")
	public void new_book_response_should_contains_title_description_and_page_count(String expectedTitle,
			String expectedDescription, Integer expectPageCount) {

		assertEquals(res.jsonPath().getString("title"), expectedTitle, "Title mismatch!");
		assertEquals(res.jsonPath().getString("description"), expectedDescription, "Description mismatch!");
		assertEquals(res.jsonPath().getInt("pageCount"), expectPageCount, "Page count mismatch!");

	}

	@Given("change the Book details with ID {int} to have id {int}, title {string}, description {string}, pageCount {int}, excerpt {string}, publishDate {string}")
	public void change_the_book_details_with_id_to_have_id_title_description_page_count_excerpt_publish_date(
			Integer bid, Integer id, String title, String description, Integer pageCount, String excerpt,
			String publishDate) {

		payload = new Facker_Books_InputPojo();

		payload.setId(id);
		payload.setTitle(title);
		payload.setDescription(description);
		payload.setPageCount(pageCount);
		payload.setExcerpt(excerpt);
		payload.setPublishDate(publishDate);

		res = changeBook(bid, payload);
	}

	@Then("changed book details response should contains title {string}")
	public void changed_book_details_response_should_contains_title(String expectedTitle) {

		assertEquals(res.jsonPath().getString("title"), expectedTitle, "Title mismatch!");

	}

	@Given("delete the book with id {int}")
	public void delete_the_book_with_id(Integer id) {
		
		res = deleteBook(id);

	}

}
