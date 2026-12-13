package com.apiframework.tests.toolshop;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.apiframework.clients.CartClient;
import com.apiframework.clients.ProductClient;

public class CartTests {

	private final ProductClient productClient = new ProductClient();
	private final CartClient cartClient = new CartClient();

	@Test(groups = "smoke", description = "Create a cart and add the product")
	void createCartAddProduct() {

		String productId = productClient.findInStockProductId();
		String cartId = cartClient.createCart();
		String result = cartClient.addItem(cartId, productId, 1);
		Assert.assertEquals(result, "item added or updated");
	}
}
