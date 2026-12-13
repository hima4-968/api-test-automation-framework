package com.apiframework.clients;

import static io.restassured.RestAssured.given;

import com.apiframework.models.request.InvoiceRequest;
import com.apiframework.routes.Routes;
import com.apiframework.specs.Specs;

import io.restassured.response.Response;

public class InvoiceClient {

	public Response checkout(String token, InvoiceRequest invoice) {
		return given().spec(Specs.toolshop()).auth().oauth2(token).body(invoice).when().post(Routes.TOOLSHOP_INVOICES)
				.then().log().ifValidationFails().extract().response();
	}
}
