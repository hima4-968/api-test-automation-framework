package com.apiframework.models.request;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class) // firstName ⇄ first_name
public class RegisterRequest {
	/*
	 * { "first_name": "Hima", "last_name": "Tester", "address": { "street":
	 * "MG Road", "house_number": "12", "city": "Hyderabad", "state": "Telangana",
	 * "country": "India", "postal_code": "500001" }, "phone": "9876543210", "dob":
	 * "1995-05-15", "password": "Test@12345!", "email": "hima.tester.1212@mail.com"
	 * }
	 */

	private String firstname;
	private String lastname;
	private Address address;
	private String phone;
	private String dob;
	private String password;
	private String email;

	public String getFirstName() {
		return firstname;
	}

	public void setFirstName(String firstname) {
		this.firstname = firstname;
	}

	public String getLastName() {
		return lastname;
	}

	public void setLastName(String lastname) {
		this.lastname = lastname;
	}

	public Address getAddress() {
		return address;
	}

	public void setAddress(Address address) {
		this.address = address;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getDob() {
		return dob;
	}

	public void setDob(String dob) {
		this.dob = dob;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	// ── nested object: "address": { ... } ──
	@JsonInclude(JsonInclude.Include.NON_NULL)
	@JsonIgnoreProperties(ignoreUnknown = true)
	@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class) // houseNumber ⇄ house_number
	public static class Address {
		private String street;
		private String housenumber;
		private String city;
		private String state;
		private String country;
		private String postalcode;

		public String getStreet() {
			return street;
		}

		public void setStreet(String street) {
			this.street = street;
		}

		public String getHouseNumber() {
			return housenumber;
		}

		public void setHouseNumber(String housenumber) {
			this.housenumber = housenumber;
		}

		public String getCity() {
			return city;
		}

		public void setCity(String city) {
			this.city = city;
		}

		public String getState() {
			return state;
		}

		public void setState(String state) {
			this.state = state;
		}

		public String getCountry() {
			return country;
		}

		public void setCountry(String country) {
			this.country = country;
		}

		public String getPostalCode() {
			return postalcode;
		}

		public void setPostalCode(String postalcode) {
			this.postalcode = postalcode;
		}

	}

}
