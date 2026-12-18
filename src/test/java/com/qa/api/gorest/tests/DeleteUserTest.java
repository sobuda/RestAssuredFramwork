package com.qa.api.gorest.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.api.base.BaseTest;
import com.qa.api.constants.AuthType;
import com.qa.api.pojo.User;
import com.qa.api.utils.FakeDataUsingUUID;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class DeleteUserTest extends BaseTest{

	@Test
	public void deleteUserTest() {
		
		String name =FakeDataUsingUUID.fakeName();
		String email = FakeDataUsingUUID.fakeEmail();
//		1.Create User
		User user = User.builder()
					.name(name)
					.email(email)
					.gender("male")
					.status("active")
					.build();

		Response responsePost = restClient.post(BASE_URL_GOREST, ENDPOINT_GOREST_USERS, 
				user, null, null, AuthType.BEARER_TOKEN	, ContentType.JSON);
		
		Assert.assertEquals(responsePost.jsonPath().getString("name"), user.getName());
		Assert.assertNotNull(responsePost.jsonPath().getString("id"));
		Assert.assertTrue(responsePost.statusLine().contains("Created"));
		
		String userID = responsePost.jsonPath().getString("id");
		System.out.println("Created User ID : " +userID);
		
		
//		2.Get User after create	
		
		Response responseGet = restClient.get(BASE_URL_GOREST, ENDPOINT_GOREST_USERS+"/"+userID, null, null, AuthType.BEARER_TOKEN, ContentType.JSON);
		
		Assert.assertEquals(responseGet.jsonPath().getString("id"), userID);
		Assert.assertTrue(responseGet.statusLine().contains("OK"));
		
//		3. Delete User
//	    204
//		No Content
		Response responseDel = restClient.delete(BASE_URL_GOREST, ENDPOINT_GOREST_USERS+"/"+userID, null, null, AuthType.BEARER_TOKEN, ContentType.JSON);
		Assert.assertTrue(responseDel.statusLine().contains("No Content"));
		
//		4.Get User After Delete
//		404
//		Not Found
//		 "message": "Resource not found"
		responseGet = restClient.get(BASE_URL_GOREST, ENDPOINT_GOREST_USERS+"/"+userID, null, null, AuthType.BEARER_TOKEN, ContentType.JSON);
		Assert.assertEquals(responseGet.statusCode(),404);
		Assert.assertEquals(responseGet.jsonPath().getString("message"),"Resource not found");
		
		
	}
	
	
}
