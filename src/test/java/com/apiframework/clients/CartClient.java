package com.apiframework.clients;

import static io.restassured.RestAssured.given;

import com.apiframework.models.request.CartItemRequest;
import com.apiframework.routes.Routes;
import com.apiframework.specs.Specs;

public class CartClient {

	
	public String createCart() {
		return given().spec(Specs.toolshop()).when().post(Routes.TOOLSHOP_CARTS).then().log().ifValidationFails()
				.statusCode(201).extract().path("id");
	}
	
	public String addItem(String cartId, String productId, int quantity)
	{
		CartItemRequest item = new CartItemRequest();
		item.setProductId(productId);
		item.setQuantity(quantity);
		return given().spec(Specs.toolshop()).pathParam("cartId", cartId).body(item).when().post(Routes.TOOLSHOP_CART_BY_ID).then().log().ifValidationFails()
				.statusCode(200).extract().path("result");
	}
	
}
	

