package com.apiframework.data;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.apiframework.models.request.Booking;
import com.apiframework.models.request.BookingDates;
import com.apiframework.models.request.CreateUserRequest;
import com.apiframework.models.request.InvoiceRequest;
import com.apiframework.models.request.Pet;
import com.apiframework.models.request.RegisterRequest;

import net.datafaker.Faker;

public final class DataFactory {

	private static final Faker FAKER = new Faker();

	private DataFactory() {
		// only static methods: no objects needed
	}

	/** A brand-new, realistic booking: different on every call. */
	public static Booking randomBooking() {
		// dates: check-in 10–60 days from today, stay 1–7 nights
		LocalDate checkin = LocalDate.now().plusDays(FAKER.number().numberBetween(10, 60));
		LocalDate checkout = checkin.plusDays(FAKER.number().numberBetween(1, 7));

		BookingDates dates = new BookingDates();
		dates.setCheckin(checkin.toString());
		dates.setCheckout(checkout.toString());

		Booking booking = new Booking();
		booking.setFirstname(FAKER.name().firstName());
		booking.setLastname(FAKER.name().lastName());
		booking.setTotalprice(FAKER.number().numberBetween(100, 5000));
		booking.setDepositpaid(FAKER.bool().bool());
		booking.setBookingdates(dates);
		booking.setAdditionalneeds(FAKER.options().option("Breakfast", "Late checkout", "Airport pickup", "Extra bed"));
		return booking;
	}

	public static CreateUserRequest randomUser() {
		CreateUserRequest user = new CreateUserRequest();
		user.setName(FAKER.name().fullName());
		user.setEmail(FAKER.name().firstName().toLowerCase() + "." + System.currentTimeMillis() + "@mail.com");
		user.setGender(FAKER.options().option("male", "female"));
		user.setStatus("active");
		return user;
	}

	public static Pet randomPet() {

		Pet.Category dogs = new Pet.Category();
		dogs.setId(FAKER.number().numberBetween(1, 100));
		dogs.setName(FAKER.options().option("Dogs", "Cats", "Birds"));

		Pet.Tag friendly = new Pet.Tag();
		friendly.setId(FAKER.number().numberBetween(1, 10));
		friendly.setName(FAKER.options().option("friendly", "playful"));

		Pet.Tag vaccinated = new Pet.Tag();
		vaccinated.setId(FAKER.number().numberBetween(1, 10));
		vaccinated.setName(FAKER.options().option("vaccinated", "trained"));

		List<Pet.Tag> tags = new ArrayList<>();
		tags.add(friendly);
		tags.add(vaccinated);

		List<String> photoUrls = new ArrayList<>();
		photoUrls.add(FAKER.internet().image());

		Pet pet = new Pet();
		pet.setId(FAKER.number().numberBetween(1_000_000_000L, 9_999_999_999L));
		pet.setCategory(dogs);
		pet.setName(FAKER.name().fullName());
		pet.setPhotoUrls(photoUrls);
		pet.setTags(tags);
		pet.setStatus(FAKER.options().option("available", "pending", "sold"));

		return pet;
	}

	public static RegisterRequest randomCustomer() {
		RegisterRequest.Address address = new RegisterRequest.Address();
		address.setStreet("Adrienne Parkway");
		address.setHouseNumber("12345");
		address.setCity("South Travisview");
		address.setState("Arkansas");
		address.setCountry("IN");
		address.setPostalCode("560049");

		RegisterRequest customer = new RegisterRequest();
		customer.setFirstName(FAKER.name().firstName());
		customer.setLastName(FAKER.name().lastName());
		customer.setAddress(address);
		customer.setPhone(FAKER.number().digits(10));
		customer.setDob(LocalDate.now().minusYears(30).toString());
		customer.setPassword("Test@" + FAKER.number().digits(6));
		customer.setEmail("test" + "." + System.currentTimeMillis() + "@mail.com");

		return customer;
	}

	public static InvoiceRequest invoiceFor(RegisterRequest customer, String cartId) {
		InvoiceRequest.PaymentDetails payment = new InvoiceRequest.PaymentDetails();
		payment.setAccountName(customer.getFirstName() + " " + customer.getLastName());
		payment.setAccountNumber(FAKER.number().digits(10));
		payment.setBankName("Test Bank");

		InvoiceRequest invoice = new InvoiceRequest();
		invoice.setBillingStreet(customer.getAddress().getStreet());
		invoice.setBillingCity(customer.getAddress().getCity());
		invoice.setBillingState(customer.getAddress().getState());
		invoice.setBillingCountry(customer.getAddress().getCountry());
		invoice.setBillingPostalCode(customer.getAddress().getPostalCode());
		invoice.setPaymentMethod("bank-transfer");
		invoice.setCartId(cartId);
		invoice.setPaymentDetails(payment);
		return invoice;
	}
}