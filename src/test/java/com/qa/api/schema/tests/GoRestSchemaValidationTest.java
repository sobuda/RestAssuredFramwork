package com.qa.api.schema.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.api.base.BaseTest;
import com.qa.api.constants.AuthType;
import com.qa.api.manager.ConfigManager;
import com.qa.api.pojo.User;
import com.qa.api.utils.SchemaValidator;
import com.qa.api.utils.StringUtils;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class GoRestSchemaValidationTest extends BaseTest{
	
	@Test
	public void getUsersSchemaTest() {
		
		ConfigManager.set("bearertoken", "gorest_z4GXC6p3YR8HUWQYJG8VQA3QxCynzkKyquhEnsoHmFS3D0nW9");
		
		Response response=restClient.get(BASE_URL_GOREST, ENDPOINT_GOREST_USERS, null, null, AuthType.GOREST_BEARER_TOKEN, ContentType.JSON);
		
		Assert.assertTrue(SchemaValidator.validateSchema(response,"schema/getAllUsersSchema.json"));
		
	}
	
	@Test
	public void createUserSchemaTest() {
		ConfigManager.set("bearertoken", "gorest_z4GXC6p3YR8HUWQYJG8VQA3QxCynzkKyquhEnsoHmFS3D0nW9");
		
		String name = StringUtils.createName();
		String email = name.replaceAll("\\s+", "") + "@apiautomation.com";
		
		User user = new User(null,name, email, "female", "active");

		Response response = restClient.post(BASE_URL_GOREST, ENDPOINT_GOREST_USERS, user, null, null, AuthType.GOREST_BEARER_TOKEN, ContentType.JSON);
		
		Assert.assertTrue(SchemaValidator.validateSchema(response, "schema/createuserschema.json"));
		
	}

}
