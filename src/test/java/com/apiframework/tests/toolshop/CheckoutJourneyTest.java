package com.apiframework.tests.toolshop;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.apiframework.clients.CartClient;
import com.apiframework.clients.InvoiceClient;
import com.apiframework.clients.ProductClient;
import com.apiframework.clients.ToolshopAuthClient;
import com.apiframework.data.DataFactory;
import com.apiframework.models.request.InvoiceRequest;
import com.apiframework.models.request.RegisterRequest;

import io.restassured.response.Response;

public class CheckoutJourneyTest {

	private final ToolshopAuthClient authClient = new ToolshopAuthClient();
	private final ProductClient productClient = new ProductClient();
	private final CartClient cartClient = new CartClient();
	private final InvoiceClient invoiceClient = new InvoiceClient();

	@Test(groups = "e2e", description = "A new customer can buy an in-stock product end to end")
	void customerCanBuyProductEndToEnd() {
		RegisterRequest customer = DataFactory.randomCustomer();
		authClient.register(customer);
		String token = authClient.login(customer.getEmail(), customer.getPassword());
		String productId = productClient.findInStockProductId();
		String cartId = cartClient.createCart();
		cartClient.addItem(cartId, productId, 1);
		InvoiceRequest invoice = DataFactory.invoiceFor(customer, cartId);
		Response response = invoiceClient.checkout(token, invoice);
		Assert.assertEquals(response.statusCode(), 201, "Checkout failed: " + response.asString());
		Assert.assertTrue(response.jsonPath().getString("invoice_number").startsWith("INV-"), "Invoice number should start with INV-");
		Assert.assertTrue(response.jsonPath().getDouble("total") > 0, "Total should be positive");
		Assert.assertEquals(response.jsonPath().getString("billing_city"), invoice.getBillingCity());
	}
}