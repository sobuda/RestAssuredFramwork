package com.qa.api.utils;

import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;

public class SchemaValidator {
	
	public static boolean validateSchema(Response response,String schemaFilePath) {
		
		try {
		response.then().assertThat().body(JsonSchemaValidator.matchesJsonSchemaInClasspath(schemaFilePath));
		System.out.println("Scema Validation Passed: "+schemaFilePath);
		return true;
		}
		catch(Exception e) {
			System.out.println("Schema Validation Failed. "+e.getMessage());
			return false;
		}
		
		
	}

}
