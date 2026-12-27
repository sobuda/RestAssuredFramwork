package com.qa.api.client;

import static io.restassured.RestAssured.expect;
import static org.hamcrest.Matchers.anyOf;
import static org.hamcrest.Matchers.equalTo;

import java.io.File;
import java.util.Base64;
import java.util.Map;

import com.aventstack.chaintest.plugins.ChainTestListener;
import com.qa.api.constants.AuthType;
import com.qa.api.exceptions.APIException;
import com.qa.api.manager.ConfigManager;

import io.qameta.allure.Step;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class RestClient {

	private ResponseSpecification response200 = expect().statusCode(200);
	private ResponseSpecification response201 = expect().statusCode(201);
	private ResponseSpecification response204 = expect().statusCode(204);

	private ResponseSpecification response200or201 = expect().statusCode(anyOf(equalTo(200), equalTo(201)));
	private ResponseSpecification response200or404 = expect().statusCode(anyOf(equalTo(200), equalTo(404),equalTo(401)));

	
	private ResponseSpecification response404 = expect().statusCode(400);

	private RequestSpecification setUpRequest(String baseUrl, AuthType authType, ContentType contentType) {
		
		ChainTestListener.log("Base URl: "+baseUrl);
		ChainTestListener.log("Base URl: "+authType.toString());
		
		RequestSpecification request = RestAssured.given().log().all().baseUri(baseUrl).contentType(contentType)
				.accept(contentType);

		switch (authType) {
		
		case GOREST_BEARER_TOKEN:
	        request.header("Authorization", "Bearer " + ConfigManager.get("gorest.bearertoken"));
	        break;

	    case CONTACTS_BEARER_TOKEN:
	        request.header("Authorization", "Bearer " + ConfigManager.get("contacts.bearertoken"));
	        break;
		case GITHUB_BEARER_TOKEN:
			request.header("Authorization", "Bearer " + ConfigManager.get("github.bearertoken"));
			break;

		case BASIC_AUTH:
			request.header("Authorization", "Basic " +generateBasicAuthToken() );
			break;

		case API_TOKEN:
			request.header("x-api-key", "key");
			break;
		case DIGESTIVE_AUTH:
			request.header("Basic", "Basic " + "token");
			break;

		case NO_AUTH:
			System.out.println("Auth Not Required");
			break;

		default:
			throw new APIException("====== INVALID AUTH =======");
		}

		return request;

	}

	
	private String generateBasicAuthToken() {
		String credentials = ConfigManager.get("basicauthusername")+":"+ConfigManager.get("basicauthpassword");
		
		return Base64.getEncoder().encodeToString(credentials.getBytes());
	}
	
	
	
	private void applyParams(RequestSpecification request, Map<String, String> queryParams,
			Map<String, String> pathParams) {

		ChainTestListener.log("Query Params: "+queryParams);
		ChainTestListener.log("Path Params: "+pathParams);
		
		if (queryParams != null) {
			request.queryParams(queryParams);

		}

		if (pathParams != null) {
			request.pathParams(pathParams);
		}

	}

	/**
	 * GET CALL
	 * 
	 * This Method is used for GET Calls
	 * 
	 * @param baseUrl
	 * @param endPoint
	 * @param queryParams
	 * @param pathParams
	 * @param authType
	 * @param contentType
	 * @return
	 */

	@Step("GET Call with baseURL: {0}, endPoint: {1}")
	public Response get(String baseUrl, String endPoint, Map<String, String> queryParams,
			Map<String, String> pathParams, AuthType authType, ContentType contentType) {
		RequestSpecification request = setUpRequest(baseUrl, authType, contentType);
		applyParams(request, queryParams, pathParams);

		Response response = request.get(endPoint).then().spec(response200or404).extract().response();

		response.prettyPrint();
		return response;
	}

	/**
	 * POST CALL WITH ANY BODY TYPE EXCEPT FILE
	 * 
	 * @param <T>
	 * @param baseUrl
	 * @param endPoint
	 * @param body
	 * @param queryParams
	 * @param pathParams
	 * @param authType
	 * @param contentType
	 * @return
	 */
	public <T> Response post(String baseUrl, String endPoint, T body, Map<String, String> queryParams,
			Map<String, String> pathParams, AuthType authType, ContentType contentType) {

		RequestSpecification request = setUpRequest(baseUrl, authType, contentType);

		applyParams(request, queryParams, pathParams);

		Response response = request.body(body).post(endPoint).then().log().all().extract().response();

		response.prettyPrint();
		return response;
	}

	public String  post(String baseUrl, String endPoint, String client_id, String client_secret,
			String authcode,String redirect_uri,String contentType) {

		String access_token = RestAssured.given()
	    .baseUri(baseUrl)
//	    .header("Accept", "application/json") 
//	    .contentType(contentType)
	    .accept(contentType)  // Required so GitHub returns JSON
	    .formParam("client_id", client_id)
	    .formParam("client_secret", client_secret)
	    .formParam("code", authcode)
	    .formParam("redirect_uri", redirect_uri)
	    .when()
	    .post(endPoint)
	    .then()
	    .statusCode(200)
	    .extract().path("access_token");
		System.out.println("AccessToken: "+access_token);
		return access_token;
	}
	
	
	
	
	
	
	
	
	
	/**
	 * POST CALL WITH BODY TYPE AS FILE
	 * 
	 * @param baseUrl
	 * @param endPoint
	 * @param file
	 * @param queryParams
	 * @param pathParams
	 * @param authType
	 * @param contentType
	 * @return
	 */
	public Response post(String baseUrl, String endPoint, File file, Map<String, String> queryParams,
			Map<String, String> pathParams, AuthType authType, ContentType contentType) {

		RequestSpecification request = setUpRequest(baseUrl, authType, contentType);

		applyParams(request, queryParams, pathParams);

		Response response = request.body(file).post(endPoint).then().spec(response200or201).extract().response();

		response.prettyPrint();
		return response;
	}

	public <T> Response put(String baseUrl, String endPoint, T body, Map<String, String> queryParams,
			Map<String, String> pathParams, AuthType authType, ContentType contentType) {

		RequestSpecification request = setUpRequest(baseUrl, authType, contentType);

		applyParams(request, queryParams, pathParams);

		Response response = request.body(body).put(endPoint).then().log().all().spec(response200).extract().response();

		response.prettyPrint();
		return response;
	}

	public <T> Response patch(String baseUrl, String endPoint, T body, Map<String, String> queryParams,
			Map<String, String> pathParams, AuthType authType, ContentType contentType) {

		RequestSpecification request = setUpRequest(baseUrl, authType, contentType);

		applyParams(request, queryParams, pathParams);

		Response response = request.body(body).patch(endPoint).then().log().all().spec(response200).extract().response();

		response.prettyPrint();
		return response;
	}
	
	
	public  Response delete(String baseUrl, String endPoint, Map<String, String> queryParams,
			Map<String, String> pathParams, AuthType authType, ContentType contentType) {

		RequestSpecification request = setUpRequest(baseUrl, authType, contentType);

		applyParams(request, queryParams, pathParams);

		Response response = request.delete(endPoint).then().log().all().spec(response204).extract().response();

		response.prettyPrint();
		return response;
	}


	public ResponseSpecification getResponse201() {
		return response201;
	}


	public void setResponse201(ResponseSpecification response201) {
		this.response201 = response201;
	}

}
