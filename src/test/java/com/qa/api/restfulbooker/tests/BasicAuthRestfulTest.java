package com.qa.api.restfulbooker.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.api.base.BaseTest;
import com.qa.api.constants.AuthType;
import com.qa.api.pojo.RestfulBooker;
import com.qa.api.pojo.RestfulBooker.BookingDates;
import com.qa.api.utils.RandomTestDataUtil;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class BasicAuthRestfulTest extends BaseTest{
	
	@Test
	public void BasicAuthTest() {
		
		BookingDates bookingdates = new BookingDates("2026-12-29", "2027-01-09");
		RestfulBooker rest = RestfulBooker.builder()
				.firstname(RandomTestDataUtil.getRandomFirstName())
				.lastname(RandomTestDataUtil.getRandomLastName())
				.totalprice(138)
				.depositpaid(true)
				.bookingdates(bookingdates)
				.additionalneeds("Lunch").build();
		
		Response responsePost = restClient.post(BASE_URL_RESTFULBOOKER_API, ENDPOINT_RESTFULBOOKER_API, rest, null, null, AuthType.BASIC_AUTH, ContentType.JSON);
		
		
		
		
//		Response response = restClient.put(BASE_URL_RESTFULBOOKER_API, ENDPOINT_RESTFULBOOKER_API, rest, null, null, AuthType.BASIC_AUTH, ContentType.JSON);
//		
//		Assert.assertEquals(response.getStatusCode(), 200);
//		
//		Response responseGet = restClient.get(BASE_URL_RESTFULBOOKER_API, ENDPOINT_RESTFULBOOKER_API, null, null, AuthType.BASIC_AUTH, ContentType.JSON);
//		
//		Assert.assertEquals(response.getStatusCode(), 200);

		
	}

}
