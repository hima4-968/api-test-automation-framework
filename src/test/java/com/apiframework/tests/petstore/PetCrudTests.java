package com.apiframework.tests.petstore;

import java.io.File;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.apiframework.clients.PetClient;
import com.apiframework.data.DataFactory;
import com.apiframework.models.request.Pet;

import io.restassured.response.Response;

public class PetCrudTests {

	private long id;
	private final PetClient petClient = new PetClient();
	private Pet sentRequest;

	@Test(groups = "smoke", description = "A new pet is created and returned with an id")
	void createPetShouldReturnIdAndSameData() {
		sentRequest = DataFactory.randomPet();
		Pet created = petClient.createPet(sentRequest);
		id = created.getId();
		Assert.assertTrue(id > 0, "PetId id should be positive");
		Assert.assertEquals(created.getName(), sentRequest.getName());
		Assert.assertEquals(created.getCategory().getName(), sentRequest.getCategory().getName());
		Assert.assertEquals(created.getTags().get(0).getId(), sentRequest.getTags().get(0).getId());
		Assert.assertEquals(created.getStatus(), sentRequest.getStatus());
	}

	@Test(dependsOnMethods = "createPetShouldReturnIdAndSameData", description = "reading pet is created and returned with an id")
	void getPetShouldReturnIdAndcreatedData() {
		Pet fetched = petClient.getPet(id);
		Assert.assertEquals(fetched.getId().longValue(), id);
		Assert.assertEquals(fetched.getName(), sentRequest.getName());
		Assert.assertEquals(fetched.getCategory().getName(), sentRequest.getCategory().getName());
		Assert.assertEquals(fetched.getTags().get(0).getId(), sentRequest.getTags().get(0).getId());
		Assert.assertEquals(fetched.getStatus(), sentRequest.getStatus());
	}

	@Test(dependsOnMethods = "createPetShouldReturnIdAndSameData", description = "reading pet is created and returned with an id as XML response")
	void getPetAsXmlShouldReturnSamePet() {
		Response response = petClient.getPetAsXml(id);
		Assert.assertEquals(response.statusCode(), 200);
		Assert.assertTrue(response.contentType().contains("xml"), "Response should be XML");
		Assert.assertEquals(response.xmlPath().getLong("Pet.id"), id);
		Assert.assertEquals(response.xmlPath().getString("Pet.name"), sentRequest.getName());
		Assert.assertEquals(response.xmlPath().getString("Pet.category.name"), sentRequest.getCategory().getName());
		Assert.assertEquals(response.xmlPath().getInt("Pet.tags.tag[0].id"), sentRequest.getTags().get(0).getId());
		Assert.assertEquals(response.xmlPath().getString("Pet.status"), sentRequest.getStatus());
	}

	@Test(dependsOnMethods = "createPetShouldReturnIdAndSameData", description = "upload the image to specific id successfully")
	void uploadImageShouldSucceed() {
		File photo = new File("src/test/resources/files/dogs.jpg");
		Response response = petClient.uploadImage(id, photo);
		Assert.assertEquals(response.statusCode(), 200);
		Assert.assertTrue(response.jsonPath().getString("message").contains("dogs.jpg"));
	}

	@Test(dependsOnMethods = { "getPetAsXmlShouldReturnSamePet",
			"uploadImageShouldSucceed" }, description = "delete pet id should return 200")
	void deletePetIdShouldReturn200() {
		Response response = petClient.deletePet(id);
		Assert.assertEquals(response.statusCode(), 200);
	}

	@Test(dependsOnMethods = "deletePetIdShouldReturn200", description = "delete pet id should return 404 on get")
	void getPetIdShouldReturn404AfterDelete() {
		Response response = petClient.getPetResponse(id);
		Assert.assertEquals(response.statusCode(), 404);
	}
}
