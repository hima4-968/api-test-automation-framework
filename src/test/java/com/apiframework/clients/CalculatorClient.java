package com.apiframework.clients;

import static io.restassured.RestAssured.given;

import com.apiframework.specs.Specs;
import com.apiframework.utils.TemplateLoader;

import io.restassured.response.Response;

public class CalculatorClient {

	private Response call(String op, int a, int b) {
		String body = TemplateLoader.load("soap/calculator.xml").replace("{{a}}", String.valueOf(a))
				.replace("{{b}}", String.valueOf(b)).replace("{{op}}", op);
		return given().spec(Specs.soap()).header("SOAPAction", "http://tempuri.org/" + op).body(body).when().post()
				.then().log().ifValidationFails().extract().response();
	}

	public Response add(int a, int b) {
		return call("Add", a, b);
	}

	public Response subtract(int a, int b) {
		return call("Subtract", a, b);
	}

	public Response multiply(int a, int b) {
		return call("Multiply", a, b);
	}

	public Response divide(int a, int b) {
		return call("Divide", a, b);
	}
}
