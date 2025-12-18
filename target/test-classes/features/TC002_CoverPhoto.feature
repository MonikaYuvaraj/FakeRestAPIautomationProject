Feature: CoverPhotos API Testing

 @sm1
  Scenario: Create a new CoverPhoto and validate the response
    Given User creates a cover photo with id 15, idBook 12 and url "https://wallpaperaccess.com/full/3228833.jpg"
    Then User should receive status code 200
    And CoverPhoto response should contain idBook 12
    
   @sm2 
  Scenario: Get a CoverPhoto by ID
    Given User retrieves the cover photo with id 10
    Then User should receive status code 200
    And Response should contain cover photo id 10
  @sm3
  Scenario: Update a CoverPhoto by ID
    Given User updates the cover photo with id 7 to have bid 15 idBook 15 and url "https://www.wpbeginner.com/wp-content/uploads/2023/10/preview-of-an-image-in-jpeg.jpg"
    Then User should receive status code 200
    And CoverPhoto response should contain idBook 15
  @sm4
  Scenario: Delete a CoverPhoto by ID
    Given User deletes the cover photo with id 9
    Then User should receive status code 200
