Feature: opencart LoginPage, HomePage, SearchResultsPage

Scenario: Login page
	Given I goto opencart homepage 
	When I navigate to my account and go to login
	And I enter valid credentials
	Then I check for my account page Heading
	
Scenario: Product search
	Given Open OpenCart homepage
	When Search for product “laptop” in the search bar
	And Click search
	Then Verify product results contain “laptop”
	
Scenario: Add Product to Cart
	Given Open OpenCart homepage second time
	When Search for “music”
	And Click “Add to Cart” button for music
	Then Verify success message appears "The product has been added to your shopping cart"