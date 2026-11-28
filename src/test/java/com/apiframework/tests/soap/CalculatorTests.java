package com.apiframework.tests.soap;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.apiframework.clients.CalculatorClient;

import io.restassured.response.Response;

public class CalculatorTests {

	private final CalculatorClient calculatorClient = new CalculatorClient();
	
	@Test(dataProvider = "addData", groups = "smoke", description = "Add returns the correct sum")
	void addShouldReturnSum(int a, int b, int expected)
	{
		Response response = calculatorClient.add(a, b);
		Assert.assertEquals(response.getStatusCode(), 200);
		Assert.assertEquals(response.xmlPath().getInt("Envelope.Body.AddResponse.AddResult"), expected);
	}
	
	@Test(dataProvider = "subtractData", groups = "smoke", description = "Subtract returns the correct difference")
	void subtractShouldReturnDifference(int a, int b, int expected)
	{
		Response response = calculatorClient.subtract(a, b);
		Assert.assertEquals(response.getStatusCode(), 200);
		Assert.assertEquals(response.xmlPath().getInt("Envelope.Body.SubtractResponse.SubtractResult"), expected);
	}
	
	
	@Test(dataProvider = "multiplyData", groups = "smoke", description = "Multiply returns the correct product")
	void multiplyShouldReturnProduct(int a, int b, int expected)
	{
		Response response = calculatorClient.multiply(a, b);
		Assert.assertEquals(response.getStatusCode(), 200);
		Assert.assertEquals(response.xmlPath().getInt("Envelope.Body.MultiplyResponse.MultiplyResult"), expected);
	}
	
	@Test(dataProvider = "divideData", groups = "smoke", description = "divide returns the correct quotient")
	void divideShouldReturnQuotient(int a, int b, int expected)
	{
		Response response = calculatorClient.divide(a, b);
		Assert.assertEquals(response.getStatusCode(), 200);
		Assert.assertEquals(response.xmlPath().getInt("Envelope.Body.DivideResponse.DivideResult"), expected);
	}
	
	@Test(description = "Dividing by zero returns a SOAP fault")
	void divideByZeroShouldReturnFault()
	{
		Response response = calculatorClient.divide(5,0);
		Assert.assertEquals(response.getStatusCode(), 500);
		Assert.assertTrue(response.xmlPath().getString("Envelope.Body.Fault.faultstring").contains("Server was unable to process request"), "Should return a SOAP fault");
	}
	@DataProvider(name = "addData")
	public Object[][] addData() {
		return new Object[][] {
				// int a int b int expected 
				  { 5,    3,   8},
				  { 0,    0,   0} ,
				  {-4,    4,   0} };
	}
	
	@DataProvider(name = "subtractData")
	public Object[][] subtractData() {
		return new Object[][] {
				// int a int b int expected 
				  { 5,    3,   2},
				  { 0,    0,   0} ,
				  {-4,    4,   -8} };
	}
	
	@DataProvider(name = "multiplyData")
	public Object[][] multiplyData() {
		return new Object[][] {
				// int a int b int expected 
				  { 5,    3,   15},
				  { 0,    0,   0} ,
				  {-4,    4,   -16} };
	}
	
	@DataProvider(name = "divideData")
	public Object[][] divideData() {
		return new Object[][] {
				// int a int b int expected 
				  { 15,    3,   5},
				  { 5,     2,   2} ,
				  {-4,    4,   -1} };
	}
}
