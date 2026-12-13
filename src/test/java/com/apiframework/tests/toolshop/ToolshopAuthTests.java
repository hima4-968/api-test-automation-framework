package com.apiframework.tests.toolshop;

import com.apiframework.clients.ToolshopAuthClient;
import com.apiframework.data.DataFactory;
import com.apiframework.models.request.RegisterRequest;
import org.testng.annotations.Test;
import io.restassured.response.Response;
import org.testng.Assert;


public class ToolshopAuthTests {

	private final ToolshopAuthClient authClient = new ToolshopAuthClient();
	String token;
	
	@Test(groups = "smoke", description="A new customer can register and log in")
	void newCustomerCanRegisterAndLogin()
	{	
	    RegisterRequest customer = DataFactory.randomCustomer();
	    Response response = authClient.register(customer);
	    Assert.assertEquals(response.statusCode(), 201, "Register should return 201");
	    token = authClient.login(customer.getEmail(), customer.getPassword());
	    Assert.assertNotNull(token, "Token should not be null"); 
	    Assert.assertFalse(token.isEmpty(), "Token should not be empty");
	}
}
