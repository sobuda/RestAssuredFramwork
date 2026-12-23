package com.qa.api.products.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.fasterxml.jackson.databind.JsonMappingException;
import com.qa.api.base.BaseTest;
import com.qa.api.constants.AuthType;
import com.qa.api.pojo.Products;
import com.qa.api.utils.JSONUtils;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class ProductApiTest extends BaseTest {

	@Test
	public void productAPITest() throws JsonMappingException {

		Response response = restClient.get(BASE_URL_FAKE_PRODUCTS_API, ENDPOINT_FAKE_PRODUCTS_API, null, null,
				AuthType.NO_AUTH, ContentType.ANY);
		Assert.assertEquals(response.statusCode(), 200);
		

		Products[] products = JSONUtils.deserialize(response, Products[].class);
		
		for(Products p: products) {
			
			System.out.println("id: "+p.getId());
			System.out.println("title: "+p.getTitle());
			System.out.println("price: "+p.getPrice());
			System.out.println("description : "+p.getDescription());
			System.out.println("category : "+p.getCategory());
			System.out.println("rating.rate: "+p.getRating().getRate());
			System.out.println("rating.count: "+p.getRating().getCount());
			
		}
	
		
		
	}

}
