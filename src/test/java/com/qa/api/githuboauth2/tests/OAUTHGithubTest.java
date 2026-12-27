package com.qa.api.githuboauth2.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.qa.api.base.BaseTest;
import com.qa.api.constants.AuthType;
import com.qa.api.manager.ConfigManager;
import com.qa.api.oauthcode.GitHubGetCodeFromURL;

import io.restassured.http.ContentType;

public class OAUTHGithubTest extends BaseTest{
	
	 String clientId = ConfigManager.get("clientid_github");
     String clientSecret = ConfigManager.get("client_secret_github");
     String redirectUri = "https://example.com";

     String githubWeb = "https://" + "github.com";
     String githubApi = "https://" + "api." + "github.com";
     
     String accessToken = null;
     
//     String authUrl = githubWeb + "/login/oauth/authorize?client_id=" + clientId
//             + "&redirect_uri=" + redirectUri + "&scope=read:user";
	
	String authCode = null;
	
	@BeforeMethod(onlyForGroups = "oauthFlow")
	public void getCode() {
		authCode = GitHubGetCodeFromURL.getCodeFromURL();
		System.out.println(authCode) ;
	}

	@Test(groups = "oauthFlow", priority=1)
	public void getAccessToken() {
		 accessToken = restClient.post(BASE_URL_GITHUB_OAUTH, ENDPOINT_GITHUB_ACCESS_TOKEN, clientId, clientSecret, authCode, redirectUri, "application/json");
				 System.out.println("Access Token: "+ accessToken);
		 ConfigManager.set("githhub.bearertoken", accessToken);
		 
		 
	}
	
	@Test(priority = 2, dependsOnMethods = "getAccessToken")
	public void getGitHubUser() {
		 
		Assert.assertEquals(restClient.get(BASE_URL_GITHUB_API, ENDPOINT_GITHUB_USER, null, null, AuthType.GITHUB_BEARER_TOKEN, ContentType.ANY).getStatusCode(),401);
		
	}
	
}
