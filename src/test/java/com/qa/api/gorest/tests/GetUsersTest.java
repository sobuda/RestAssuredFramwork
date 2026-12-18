package com.qa.api.gorest.tests;

import java.util.HashMap;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.api.base.BaseTest;
import com.qa.api.constants.AuthType;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class GetUsersTest extends BaseTest{

	@Test
	public void getAllUsersTest() {
	
		Response response = restClient.get(BASE_URL_GOREST, ENDPOINT_GOREST_USERS, null, null, AuthType.BEARER_TOKEN, ContentType.JSON);
		Assert.assertTrue(response.statusLine().contains("OK"));
	}
	
	
	@Test
	public void getUsersWithQueryParamsTest() {
		Map<String, String> queryParams = new HashMap<String, String>();
		queryParams.put("name", "priya");
		queryParams.put("status", "inactive");
		
		Response response = restClient.get(BASE_URL_GOREST, ENDPOINT_GOREST_USERS, queryParams, null, AuthType.BEARER_TOKEN, ContentType.JSON);
		Assert.assertTrue(response.statusLine().contains("OK"));
	}
	
	
	@Test
	public void getSingleUserByIDTest() {
		
		String userID= "8671592";
		
		Response response = restClient.get(BASE_URL_GOREST, ENDPOINT_GOREST_USERS+"/"+userID, null,null, AuthType.BEARER_TOKEN, ContentType.JSON);
		Assert.assertTrue(response.statusLine().contains("OK"));
		Assert.assertEquals(response.jsonPath().getString("id"), userID);
	}
	
	
}
