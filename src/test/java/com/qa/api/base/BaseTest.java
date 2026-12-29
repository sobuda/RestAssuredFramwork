package com.qa.api.base;

import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Listeners;

import com.aventstack.chaintest.plugins.ChainTestListener;
import com.qa.api.client.RestClient;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;

@Listeners(ChainTestListener.class)
public class BaseTest {

	protected RestClient restClient = new RestClient();

	/** API BASE URLS */

	protected final static String BASE_URL_GOREST = "https://gorest.co.in";
	protected final static String BASE_URL_CONTACTS = "https://thinking-tester-contact-list.herokuapp.com";
	protected final static String BASE_URL_GITHUB_OAUTH = "https://" + "github.com";
	protected final static String BASE_URL_GITHUB_API = "https://" + "api." + "github.com";
	protected final static String BASE_URL_FAKE_PRODUCTS_API = "https://fakestoreapi.com";
	protected final static String BASE_URL_LOCATIONQ_API = "https://us1.locationiq.com";
	protected final static String BASE_URL_RESTFULBOOKER_API = "https://restful-booker.herokuapp.com";
	

	protected final static String ENDPOINT_GOREST_USERS = "/public/v2/users";
	protected final static String ENDPOINT_CONTACTS_LOGIN = "/users/login";
	protected final static String ENDPOINT_CONTACTS = "/contacts";
	protected final static String ENDPOINT_GITHUB_AUTHORIZE = "/login/oauth/authorize";
	protected final static String ENDPOINT_GITHUB_ACCESS_TOKEN = "/login/oauth/access_token";
	protected final static String ENDPOINT_GITHUB_USER = "/user";
	protected final static String ENDPOINT_FAKE_PRODUCTS_API = "/products";
	protected final static String ENDPOINT_LOCATIONQ_API = "/v1/search";
	protected final static String ENDPOINT_RESTFULBOOKER_API = "/booking";

	

	@BeforeTest
	public void setup() {
		if (restClient == null) {
			restClient = new RestClient();
		}
	}

	@BeforeSuite
	public void setupAllureReport() {
		RestAssured.filters(new AllureRestAssured());
	}
}
