
Feature: FackerApi Books APII Testing
	
	Scenario: Get All the Books List and validate the Response
	  Given get all the booksDetails
	  Then should recieve the response
	  Then User should receive status code 200


	Scenario: Get the specific Book by ID
		Given user retrives the Book with id 12
		Then User should receive status code 200
		And Response should contain book id 12
		
	Scenario: Create the new book and validate the Response
		Given user add new book with id 15, title "MonikaBook1", description "Details of life", pageCount 100, excerpt "Flowers are the reproductive structures of flowering plants (angiosperms), typically possessing colorful petals or sepals and containing the reproductive organs (stamens and pistils) involved in seed and fruit development. They are often the most vibrant and fragrant parts of a plant, attracting pollinators like bees and other insects.", publishDate "2025-07-28T05:14:54.056Z"
		Then User should receive status code 200
 		And new book response should contains title "MonikaBook1",description "Details of life" and pageCount 100
 		
 	Scenario: Change the book details by ID
 		Given  change the Book details with ID 198 to have id 2000, title "Monika1234", description "Details of life", pageCount 20000, excerpt "Sun are the reproductive structures of flowering plants (angiosperms), typically possessing colorful petals or sepals and containing the reproductive organs (stamens and pistils) involved in seed and fruit development. They are often the most vibrant and fragrant parts of a plant, attracting pollinators like bees and other insects.", publishDate "2025-07-28T05:14:54.056Z"
		Then User should receive status code 200
		And changed book details response should contains title "Monika1234"

	Scenario: Delete the book by id 
	 	Given delete the book with id 198
	 	Then User should receive status code 200
		 

