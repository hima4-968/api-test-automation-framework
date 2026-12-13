package com.apiframework.clients;

import static io.restassured.RestAssured.given;

import com.apiframework.routes.Routes;
import com.apiframework.specs.Specs;

public class ProductClient {

	public String findInStockProductId() {
		return given().spec(Specs.toolshop()).when().get(Routes.TOOLSHOP_PRODUCTS).then().log().ifValidationFails()
				.statusCode(200).extract().path("data.find { it.in_stock == true }.id");
	}

}
