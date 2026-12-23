package com.qa.api.utils;

import com.jayway.jsonpath.JsonPath;
import com.jayway.jsonpath.ReadContext;

import io.restassured.response.Response;

public class JSONPathUtil {

	public static <T>T read(Response response, String jsonPath) {
		
		String jsonResponse =response.getBody().asString();
		ReadContext ctx = JsonPath.parse(jsonResponse);
		
		return ctx.read(jsonPath);
		
		
	}
}
