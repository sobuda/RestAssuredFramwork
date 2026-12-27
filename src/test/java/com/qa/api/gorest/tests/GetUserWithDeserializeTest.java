package com.qa.api.gorest.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.fasterxml.jackson.databind.JsonMappingException;
import com.qa.api.base.BaseTest;
import com.qa.api.constants.AuthType;
import com.qa.api.pojo.User;
import com.qa.api.utils.FakeDataUsingUUID;
import com.qa.api.utils.JSONUtils;
import com.qa.api.utils.RandomTestDataUtil;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class GetUserWithDeserializeTest extends BaseTest {
	
	@Test
	public void getUserWithDesserializeTest() throws JsonMappingException {
		
		User user = new User(null,RandomTestDataUtil.getRandomFirstName(), FakeDataUsingUUID.fakeEmail(), "female", "active");
		
		Response response = restClient.post(BASE_URL_GOREST, ENDPOINT_GOREST_USERS, user, null, null, AuthType.GOREST_BEARER_TOKEN	, ContentType.JSON);
		
		String userId = response.jsonPath().getString("id");
		
		//Get By userId
		
		User userResponse = JSONUtils.deserialize(response, User.class);
		
		Assert.assertEquals(userResponse.getName(), user.getName());
		
		
		
	}

}
