package com.qa.api.contatcs.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.qa.api.base.BaseTest;
import com.qa.api.constants.AuthType;
import com.qa.api.manager.ConfigManager;
import com.qa.api.pojo.Contacts;
import com.qa.api.pojo.ContactsCredentials;
import com.qa.api.utils.RandomTestDataUtil;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class CreateUserTest extends BaseTest{
	
	private String tokenID;
	@BeforeClass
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
	public void createContactTest() {
		
		Contacts contact =Contacts.builder()
		.firstName(RandomTestDataUtil.getRandomFirstName())
		.lastName(RandomTestDataUtil.getRandomLastName())
		.email(RandomTestDataUtil.getRandomFullName().replaceAll("[\\s']+", "").toLowerCase()+"@contactsapi.com")
		.birthdate(RandomTestDataUtil.getRandomBirthday())
		.phone(RandomTestDataUtil.getRandomTenDigitPhone())
		.street1("1 Main St.")
		.street2("Apartment Merrion")
		.city(RandomTestDataUtil.getRandomCity())
		.stateProvince("Leinester")
		.postalCode(RandomTestDataUtil.getRandomNonZeroFiveDigitCode())
		.country(RandomTestDataUtil.getRandomSupportedCountry())
		.build();
		
		Response responsePost = restClient.post(BASE_URL_CONTACTS, ENDPOINT_CONTACTS, contact, null, null, AuthType.CONTACTS_BEARER_TOKEN, ContentType.JSON);
		Assert.assertEquals(responsePost.statusCode(),201);
		
		String userID= responsePost.jsonPath().getString("_id");
		
		System.out.println(userID); 
		
	}

}
