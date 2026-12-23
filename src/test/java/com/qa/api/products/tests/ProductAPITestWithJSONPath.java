package com.qa.api.products.tests;

import java.util.List;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.api.base.BaseTest;
import com.qa.api.constants.AuthType;
import com.qa.api.utils.JSONPathUtil;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class ProductAPITestWithJSONPath extends BaseTest{

	@Test
	public <T> void getProductsTest() {
		
		Response response =restClient.get(BASE_URL_FAKE_PRODUCTS_API, ENDPOINT_FAKE_PRODUCTS_API, null, null, AuthType.NO_AUTH	, ContentType.ANY);
		
		Assert.assertEquals(response.statusCode(), 200);
		
		String idPath = "$.[*].id";
		
		List<Number> idList=JSONPathUtil.read(response, idPath);
		
		System.out.println(idList);
		
		String ratingPath = "$.[*].rating";
		
		List<Map<String,Number>> rating = JSONPathUtil.read(response, ratingPath);
		
		System.out.println(rating);
		
		String singleTitlePath = "$.[1].title";
		
		String title1 = JSONPathUtil.read(response, singleTitlePath);
		System.out.println(title1);
		
		
		String jewelTitlePath = "$.[*].[?(@.category=='jewelery')].['id','title','price']";
		List<Map<String,T>> jewelIdTitleList = JSONPathUtil.read(response, jewelTitlePath);
		
		for(Map<String,T> e: jewelIdTitleList) {
			T id = e.get("id");
			T title =e.get("title");
			T price = e.get("price");
			
			System.out.println(id +" "+title+" "+price);
		}
		
				
	}
	
}
