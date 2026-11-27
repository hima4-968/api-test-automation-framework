package com.apiframework.clients;

import static io.restassured.RestAssured.given;

import java.io.File;

import com.apiframework.config.ConfigManager;
import com.apiframework.models.request.Pet;
import com.apiframework.routes.Routes;
import com.apiframework.specs.Specs;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class PetClient {

	public Pet createPet(Pet pet) {
		return given().spec(Specs.petstore()).body(pet).when().post(Routes.PETS).then().log().ifValidationFails()
				.statusCode(200).extract().as(Pet.class);
	}

	public Pet getPet(long id) {
		return given().spec(Specs.petstore()).pathParam("petId", id).when().get(Routes.PET_BY_ID).then().log()
				.ifValidationFails().statusCode(200).extract().as(Pet.class);
	}

	public Response getPetAsXml(long id) {
		return given().spec(Specs.petstore()).accept(ContentType.XML).pathParam("petId", id).when()
				.get(Routes.PET_BY_ID).then().log().ifValidationFails().extract().response();
	}

	public Response uploadImage(long id, File photo) {
		return given().spec(Specs.petstore()).contentType(ContentType.MULTIPART) // override JSON → multipart
				.pathParam("petId", id).multiPart("file", photo).when().post(Routes.PET_UPLOAD_IMAGE).then().log()
				.ifValidationFails().extract().response();
	}

	public Response deletePet(long id) {
		return given().spec(Specs.petstore()).header("api_key", ConfigManager.petstoreApiKey()).pathParam("petId", id)
				.when().delete(Routes.PET_BY_ID).then().log().ifValidationFails().extract().response();
	}

	public Response getPetResponse(long id) {
		return given().spec(Specs.petstore()).pathParam("petId", id).when().get(Routes.PET_BY_ID).then().log()
				.ifValidationFails().extract().response();
	}
}
