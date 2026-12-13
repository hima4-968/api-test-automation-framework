package com.apiframework.clients;

import static io.restassured.RestAssured.given;

import com.apiframework.models.request.LoginRequest;
import com.apiframework.models.request.RegisterRequest;
import com.apiframework.routes.Routes;
import com.apiframework.specs.Specs;

import io.restassured.response.Response;

public class ToolshopAuthClient {

	public Response register(RegisterRequest customer) {
		return given().spec(Specs.toolshop()).body(customer).when().post(Routes.TOOLSHOP_REGISTER).then().log()
				.ifValidationFails().statusCode(201).extract().response();

	}

	public String login(String email, String password) {
		LoginRequest loginRequest = new LoginRequest();
		loginRequest.setEmail(email);
		loginRequest.setPassword(password);
		return given().spec(Specs.toolshop()).body(loginRequest).when().post(Routes.TOOLSHOP_LOGIN).then().log()
				.ifValidationFails().statusCode(200).extract().path("access_token");
	}

}
