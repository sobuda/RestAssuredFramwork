package com.qa.api.gorest.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.aventstack.chaintest.plugins.ChainTestListener;
import com.qa.api.base.BaseTest;
import com.qa.api.constants.AuthType;
import com.qa.api.pojo.User;
import com.qa.api.utils.RandomTestDataUtil;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class DeleteUserTest extends BaseTest{

	@Test
	public void deleteUserTest() {
		
		ChainTestListener.log("Create User GoRest API");
		
		String name = RandomTestDataUtil.getRandomFullName();
		System.out.println("Name: " + name);
		String email = name.replaceAll("\\s+", "")+ System.currentTimeMillis()+"@gorest.com";
		System.out.println("Email: " + email);
//		1.Create User
		User user = User.builder()
					.name(name)
					.email(email)
					.gender("male")
					.status("active")
					.build();

		Response responsePost = restClient.post(BASE_URL_GOREST, ENDPOINT_GOREST_USERS, 
				user, null, null, AuthType.GOREST_BEARER_TOKEN	, ContentType.JSON);
		
		Assert.assertEquals(responsePost.jsonPath().getString("name"), user.getName());
		Assert.assertNotNull(responsePost.jsonPath().getString("id"));
		Assert.assertTrue(responsePost.statusLine().contains("Created"));
		
		String userID = responsePost.jsonPath().getString("id");
		System.out.println("Created User ID : " +userID);
		ChainTestListener.log("Created User ID : " +userID);
		
		
//		2.Get User after create	
		ChainTestListener.log("Get User GoRest API");
		
		Response responseGet = restClient.get(BASE_URL_GOREST, ENDPOINT_GOREST_USERS+"/"+userID, null, null, AuthType.GOREST_BEARER_TOKEN, ContentType.JSON);
		
		Assert.assertEquals(responseGet.jsonPath().getString("id"), userID);
		Assert.assertTrue(responseGet.statusLine().contains("OK"));
		
//		3. Delete User
//	    204
//		No Content
		
		Response responseDel = restClient.delete(BASE_URL_GOREST, ENDPOINT_GOREST_USERS+"/"+userID, null, null, AuthType.GOREST_BEARER_TOKEN, ContentType.JSON);
		Assert.assertTrue(responseDel.statusLine().contains("No Content"));
		ChainTestListener.log("Delete User ID : " +userID);
		ChainTestListener.log(responseDel.statusLine());
		
//		4.Get User After Delete
//		404
//		Not Found
//		 "message": "Resource not found"
		
		responseGet = restClient.get(BASE_URL_GOREST, ENDPOINT_GOREST_USERS+"/"+userID, null, null, AuthType.GOREST_BEARER_TOKEN, ContentType.JSON);
		Assert.assertEquals(responseGet.statusCode(),404);
		Assert.assertEquals(responseGet.jsonPath().getString("message"),"Resource not found");
		ChainTestListener.log("Check if the user is deleted using GET Call");
		ChainTestListener.log(responseGet.jsonPath().getString("message"));
		
		
	}
	
	
}
