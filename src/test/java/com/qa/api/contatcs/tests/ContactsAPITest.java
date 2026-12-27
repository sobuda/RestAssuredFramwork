package com.qa.api.contatcs.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.qa.api.base.BaseTest;
import com.qa.api.constants.AuthType;
import com.qa.api.manager.ConfigManager;
import com.qa.api.pojo.Contacts;
import com.qa.api.pojo.ContactsCredentials;
import com.qa.api.utils.FakeDataUsingUUID;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class ContactsAPITest extends BaseTest{

	private String tokenID;
	private String userID;
	@BeforeTest
	public void getToken() {
		
		ContactsCredentials creds =ContactsCredentials.builder()
				.email("sowmyadibdalli@gmail.com").password("Pistol1!").build();
		
		Response response = restClient.post(BASE_URL_CONTACTS, ENDPOINT_CONTACTS_LOGIN, 
				creds, null, null, AuthType.NO_AUTH, ContentType.JSON);
		
		tokenID = response.jsonPath().getString("token");
		System.out.println("token = "+tokenID);
		
		ConfigManager.set("contacts.bearertoken", tokenID);
		
	}
	
	@Test
	public void getAllContacts() {
		
		restClient.get(BASE_URL_CONTACTS, ENDPOINT_CONTACTS, null, null, AuthType.CONTACTS_BEARER_TOKEN, ContentType.JSON);
	}
	
	@Test
	public void createContact() {
		
		Contacts contact =Contacts.builder()
		.firstName(FakeDataUsingUUID.fakeName())
		.lastName("Auto")
		.email(FakeDataUsingUUID.fakeEmail())
		.birthdate("1990-01-03")
		.phone("8005555555")
		.street1("1 Main St.")
		.street2("Apartment Merrion")
		.city("Hoofddorp")
		.stateProvince("Leinester")
		.postalCode("56789")
		.country("Ireland")
		.build();
		
		Response responsePost = restClient.post(BASE_URL_CONTACTS, ENDPOINT_CONTACTS, contact, null, null, AuthType.CONTACTS_BEARER_TOKEN, ContentType.JSON);
		Assert.assertEquals(responsePost.statusCode(),201);
		
		userID= responsePost.jsonPath().getString("_id");
		
		System.out.println(userID);
		
	}
	
}
