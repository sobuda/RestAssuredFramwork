package com.qa.api.utils;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.qa.api.exceptions.APIException;

import io.restassured.response.Response;

public class JSONUtils {

	private static ObjectMapper mapper = new ObjectMapper();
	
	public static  <T> T deserialize(Response response,Class<T> targetClass) throws JsonMappingException {
		
		
				try {
					
//					mapper.setDefaultPropertyInclusion(JsonInclude.Include.NON_NULL);
//					mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
					
					return mapper.readValue(response.getBody().asString(), targetClass);
					
					
				} catch (JsonProcessingException e) {
					e.printStackTrace();
					throw new APIException("JSON Deserialize Faild..."+targetClass.getName());
					
				}
			
		
		
	}
	
}
