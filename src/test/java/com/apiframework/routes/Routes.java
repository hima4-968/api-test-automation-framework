package com.apiframework.routes;

public final class Routes {

	private Routes() {
		// only holds constants: no objects needed
	}

	// ---------- Restful Booker ----------
	public static final String BOOKER_PING = "/ping";
	public static final String BOOKER_AUTH = "/auth";
	public static final String BOOKINGS = "/booking";
	public static final String BOOKING_BY_ID = "/booking/{id}";

	// ---------- GoRest ----------
	public static final String USERS = "/users";
	public static final String USER_BY_ID = "/users/{id}";

	// ---------- Petstore ----------
	public static final String PETS = "/pet";
	public static final String PET_BY_ID = "/pet/{petId}";
	public static final String ORDERS = "/store/order";
	public static final String ORDER_BY_ID = "/store/order/{orderId}";
	public static final String PET_UPLOAD_IMAGE = "/pet/{petId}/uploadImage";

	// ---------- toolshop ----------
	public static final String TOOLSHOP_REGISTER = "/users/register";
	public static final String TOOLSHOP_LOGIN = "/users/login";
	public static final String TOOLSHOP_PRODUCTS = "/products";
	public static final String TOOLSHOP_CARTS = "/carts";
	public static final String TOOLSHOP_CART_BY_ID = "/carts/{cartId}";
	public static final String TOOLSHOP_INVOICES      = "/invoices";               
	public static final String TOOLSHOP_INVOICE_BY_ID = "/invoices/{invoiceId}"; 
}
