package com.qa.api.gorest.tests;

import java.util.HashMap;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.api.base.BaseTest;
import com.qa.api.constants.AuthType;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import io.restassured.http.ContentType;
import io.restassured.response.Response;


@Epic("Epic 100: Get User/s API Feature")
@Story("US 100: Get User API")
public class GetUsersTest extends BaseTest{

	@Description("Get All Users")
	@Owner("Sowmya")
	@Severity(SeverityLevel.CRITICAL)
	@Test
	public void getAllUsersTest() {
	
		Response response = restClient.get(BASE_URL_GOREST, ENDPOINT_GOREST_USERS, null, null, AuthType.GOREST_BEARER_TOKEN, ContentType.JSON);
		Assert.assertTrue(response.statusLine().contains("OK"));
	}
	
	@Description("Get User With Query Params")
	@Owner("Sowmya")
	@Severity(SeverityLevel.NORMAL)
	
	@Test
	public void getUsersWithQueryParamsTest() {
		Map<String, String> queryParams = new HashMap<String, String>();
		queryParams.put("name", "priya");
		queryParams.put("status", "inactive");
		
		Response response = restClient.get(BASE_URL_GOREST, ENDPOINT_GOREST_USERS, queryParams, null, AuthType.GOREST_BEARER_TOKEN, ContentType.JSON);
		Assert.assertTrue(response.statusLine().contains("OK"));
	}
	
	@Description("Get User By ID")
	@Owner("Sowmya")
	@Severity(SeverityLevel.CRITICAL)
	@Test
	public void getSingleUserByIDTest() {
		
		String userID= "8671592";
		
		Response response = restClient.get(BASE_URL_GOREST, ENDPOINT_GOREST_USERS+"/"+userID, null,null, AuthType.GOREST_BEARER_TOKEN, ContentType.JSON);
		Assert.assertTrue(response.statusLine().contains("OK"));
		Assert.assertEquals(response.jsonPath().getString("id"), userID);
	}
	
	
}
