package com.qa.api.gorest.tests;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.aventstack.chaintest.plugins.ChainTestListener;
import com.qa.api.base.BaseTest;
import com.qa.api.constants.AppConstants;
import com.qa.api.constants.AuthType;
import com.qa.api.pojo.User;
import com.qa.api.utils.ExcelUtil;
import com.qa.api.utils.FakeDataUsingUUID;
import com.qa.api.utils.StringUtils;

import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class CreateUserTest extends BaseTest{
	
	@Test
	public void createUserTestWithPOJO() {
		
		ChainTestListener.log("Create User GoRest API");
		
		String name = StringUtils.createName();
		String email = name.replaceAll("\\s+", "") + "@apiautomation.com";
		
		User user = new User(null,name, email, "female", "active");
		
		Response response = restClient.post(BASE_URL_GOREST, ENDPOINT_GOREST_USERS, user, null, null, AuthType.GOREST_BEARER_TOKEN,ContentType.JSON);
		
		Assert.assertEquals(response.jsonPath().getString("name"), name);
		Assert.assertEquals(response.jsonPath().getString("email"), email);
		Assert.assertNotNull(response.jsonPath().getString("id"));
		
		ChainTestListener.log((response.jsonPath().getString("id")));
	}
	
	
	@Test(enabled =false)
	public void createUserTestWithJSOnString() {
		
		String name = StringUtils.createName();
		String email = name.replaceAll("\\s+", "") + "@apiautomation.com";
		
		String user = """
		        {
	            "name": "%s",
	            "email": "%s",
	            "gender": "male",
	            "status": "active"
	        }
	        """.formatted(name, email);;
		
		Response response = restClient.post(BASE_URL_GOREST, ENDPOINT_GOREST_USERS, user, null, null, AuthType.GOREST_BEARER_TOKEN,ContentType.JSON);
		
		Assert.assertEquals(response.jsonPath().getString("name"), name);
		Assert.assertEquals(response.jsonPath().getString("email"), email);
		Assert.assertNotNull(response.jsonPath().getString("id"));
	}
	
	@Test(enabled =false)
	public void createUserTestWithJSONFile() {
		
		String name = FakeDataUsingUUID.fakeName();
		System.out.println("Name: "+name);
		String email = FakeDataUsingUUID.fakeEmail();
		System.out.println("Email: "+email);
		
		String user = """
		        {
	            "name": "%s",
	            "email": "%s",
	            "gender": "male",
	            "status": "active"
	        }
	        """.formatted(name, email);
		
		
		Path filePath = Path.of("src/test/resources/jsons/user.json");
        try {
			Files.createDirectories(filePath.getParent());
		} catch (IOException e) {
			
			e.printStackTrace();
		} // Ensures folder exists
        try {
			Files.writeString(filePath, user);
		} catch (IOException e) {
			
			e.printStackTrace();
		}  
        
        File jsonFile = new File("src/test/resources/jsons/user.json");
		
		Response response = restClient.post(BASE_URL_GOREST, ENDPOINT_GOREST_USERS, jsonFile, null, null, AuthType.GOREST_BEARER_TOKEN,ContentType.JSON);
		
		Assert.assertEquals(response.jsonPath().getString("name"), name);
		Assert.assertEquals(response.jsonPath().getString("email"), email);
		Assert.assertNotNull(response.jsonPath().getString("id"));
	}
	
	//Create user with DataProvider
	@DataProvider
	public User[][] getUserData() {
		return new User[][] {
			{new User(null,StringUtils.createName(),StringUtils.createName().replaceAll("\\s+", "") + "@apiautomation.com","male","active")},
			{new User(null,StringUtils.createName(),StringUtils.createName().replaceAll("\\s+", "") + "@apiautomation.com","female","inactive")},
			{new User(null,StringUtils.createName(),StringUtils.createName().replaceAll("\\s+", "") + "@apiautomation.com", "female","active")}			
		};
	}
	
	
	@Test(dataProvider = "getUserData" )
	public void createUserTest(User user) {
		createUserTestWithDataProvider(user);
	}

	@Step("Create user '{0.name}' with gender '{0.gender}' and status '{0.status}'")
	
	public void createUserTestWithDataProvider(User user) {
		
		
		Response response = restClient.post(BASE_URL_GOREST, ENDPOINT_GOREST_USERS, user, null, null, AuthType.GOREST_BEARER_TOKEN,ContentType.JSON);
		
		Assert.assertEquals(response.jsonPath().getString("name"), user.getName());
		Assert.assertEquals(response.jsonPath().getString("email"), user.getEmail());
		Assert.assertNotNull(response.jsonPath().getString("id"));
		
		ChainTestListener.log((response.jsonPath().getString("id")));
	}
	
	
	@DataProvider
	public Object[][] getExcelData(){
		return ExcelUtil.readData(AppConstants.CREATE_USER_SHEET_NAME);
	}
	

	@Test(dataProvider= "getExcelData")
	public void createUserTestWithExcel(String name, String gender, String status) {
		
		User user = new User(null, name, StringUtils.createName().replaceAll("\\s+", "") + "@apiautomation.com", gender, status);
		
		Response response = restClient.post(BASE_URL_GOREST, ENDPOINT_GOREST_USERS, user, null, null, AuthType.GOREST_BEARER_TOKEN,ContentType.JSON);
		
		Assert.assertEquals(response.jsonPath().getString("name"), user.getName());
		Assert.assertEquals(response.jsonPath().getString("email"), user.getEmail());
		Assert.assertNotNull(response.jsonPath().getString("id"));
		
	}
	
	
	
	

}
