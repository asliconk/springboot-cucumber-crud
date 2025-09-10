package com.example.apitest.steps;

import io.cucumber.java.en.*;
import io.restassured.RestAssured;
import io.restassured.response.Response;

import static org.testng.Assert.assertEquals;

public class GreetingSteps {

    private Response response;

    @When("I send a GET request to {string}")
    public void i_send_a_get_request_to(String endpoint) {
        response = RestAssured.get("http://localhost:8080" + endpoint);
    }

    @Then("the response should be {string}")
    public void the_response_should_be(String expected) {
        assertEquals(response.getBody().asString(), expected);
    }

    @When("I send a POST request to {string} with body {string}")
    public void i_send_a_post_request_to_with_body(String endpoint, String body) {
        response = RestAssured.given()
            .body(body)
            .post("http://localhost:8080" + endpoint);
}

    @When("I send a PUT request to {string} with body {string}")
    public void i_send_a_put_request_to_with_body(String endpoint, String body) {
        response = RestAssured.given()
            .body(body)
            .put("http://localhost:8080" + endpoint);
}

    @When("I send a DELETE request to {string}")
    public void i_send_a_delete_request_to(String endpoint) {
        response = RestAssured.delete("http://localhost:8080" + endpoint);
}


}
