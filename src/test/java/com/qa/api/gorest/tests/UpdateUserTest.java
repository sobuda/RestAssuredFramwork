package com.qa.api.gorest.tests;

import java.util.UUID;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.api.base.BaseTest;
import com.qa.api.constants.AuthType;
import com.qa.api.pojo.User;
import com.qa.api.utils.FakeDataUsingUUID;
import com.qa.api.utils.RandomTestDataUtil;
import com.qa.api.utils.StringUtils;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class UpdateUserTest extends BaseTest {

	@Test
	public void updateUserTest() {

		// 1. Create User
		String name = RandomTestDataUtil.getRandomFullName();
		System.out.println("Name: " + name+UUID.randomUUID().toString().substring(0, 8));
		String email = name.replaceAll("\\s+", "")+ System.currentTimeMillis()+"@gorest.com";
		System.out.println("Email: " + email);

		User user = User.builder().name(name).email(email).gender("female").status("active").build();

		Response responsePost = restClient.post(BASE_URL_GOREST, ENDPOINT_GOREST_USERS, user, null, null,
				AuthType.GOREST_BEARER_TOKEN, ContentType.JSON);

		Assert.assertEquals(responsePost.jsonPath().getString("name"), name);
		Assert.assertEquals(responsePost.jsonPath().getString("email"), email);
		Assert.assertNotNull(responsePost.jsonPath().getString("id"));

		// fetch UserID

		String userID = responsePost.jsonPath().getString("id");
		System.out.println("New UserID: " + userID);

		// 2. Get User Created

		Response responseGet = restClient.get(BASE_URL_GOREST, ENDPOINT_GOREST_USERS + "/" + userID, null, null,
				AuthType.GOREST_BEARER_TOKEN, ContentType.JSON);
		Assert.assertTrue(responseGet.statusLine().contains("OK"));
		Assert.assertEquals(responseGet.jsonPath().getString("id"), userID);

		// 3. Update User
		String upName = StringUtils.createName();

		System.out.println("OldName: " + name);
		System.out.println("Updated Name: " + upName);
		user.setName(upName);
		user.setStatus("inactive");

		Response responsePut = restClient.put(BASE_URL_GOREST, ENDPOINT_GOREST_USERS + "/" + userID, user, null, null,
				AuthType.GOREST_BEARER_TOKEN, ContentType.JSON);

		Assert.assertEquals(responsePut.jsonPath().getString("name"), upName);
		Assert.assertEquals(responsePut.jsonPath().getString("status"), "inactive");
		Assert.assertEquals(responsePut.jsonPath().getString("id"), userID);
		
		Assert.assertTrue(responseGet.statusLine().contains("OK"));

		// 4. Get User Created

		responseGet = restClient.get(BASE_URL_GOREST, ENDPOINT_GOREST_USERS + "/" + userID, null, null,
				AuthType.GOREST_BEARER_TOKEN, ContentType.JSON);
		Assert.assertTrue(responseGet.statusLine().contains("OK"));
		Assert.assertEquals(responseGet.jsonPath().getString("id"), userID);

	}

}
