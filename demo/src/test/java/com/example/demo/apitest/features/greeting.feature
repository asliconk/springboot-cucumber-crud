Feature: Greeting API

  Scenario: Default greeting
    When I send a GET request to "/api/greeting"
    Then the response should be "Hello, World!"

  Scenario: Greeting with name
    When I send a GET request to "/api/greeting?name=Asli"
    Then the response should be "Hello, Asli!"

  Scenario: Update greeting with PUT
    When I send a POST request to "/api/greeting" with body "Beste"
    And I send a PUT request to "/api/greeting/1" with body "Asli"
    Then the response should be "Updated: Hello, Asli! (id=1)"

  Scenario: Delete greeting with DELETE
    When I send a POST request to "/api/greeting" with body "Beste"
    And I send a DELETE request to "/api/greeting/1"
    Then the response should be "Deleted greeting with id=1"

  Scenario: Update non-existing greeting
    When I send a PUT request to "/api/greeting/999" with body "Asli"
    Then the response should be "Greeting with id=999 not found!"

  Scenario: Delete non-existing greeting
    When I send a DELETE request to "/api/greeting/999"
    Then the response should be "Greeting with id=999 not found!"


