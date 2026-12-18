package com.qa.api.oauthcode;

import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.qa.api.manager.ConfigManager;

public class GitHubGetCodeFromURL {

	public static String getCodeFromURL() {
		
		 String clientId = ConfigManager.get("clientid_github");
	        String redirectUri = "https://example.com";

	        String githubWeb = "https://" + "github.com";

	        // 1. Open GitHub's /login/oauth/authorize endpoint in a browser
	        WebDriver driver = new ChromeDriver();
	        String authUrl = githubWeb + "/login/oauth/authorize?client_id=" + clientId
	                + "&redirect_uri=" + redirectUri + "&scope=read:user";
	        driver.get(authUrl);

	        // 2. Log in (or pause here to log in manually if 2FA is enabled)
	        driver.findElement(By.id("login_field")).sendKeys(ConfigManager.get("github_username"));
	        driver.findElement(By.id("password")).sendKeys(ConfigManager.get("github_psw"));
	        driver.findElement(By.name("commit")).click();

	        // 3. Wait for GitHub to redirect back to your redirect_uri with ?code=...
	        new WebDriverWait(driver, Duration.ofSeconds(30))
	                .until(ExpectedConditions.urlContains("code="));

	        String redirectedUrl = driver.getCurrentUrl();
	        driver.quit();

	        // 4. Extract the 'code' query parameter from the redirect URL
	        String query;
	        String authCode = null;
			try {
				query = new URI(redirectedUrl).getQuery();
			
	        
	        for (String param : query.split("&")) {
	            String[] pair = param.split("=");
	            if (pair.length == 2 && "code".equals(pair[0])) {
	                authCode = pair[1];
	                break;
	            }
	        }
			} catch (URISyntaxException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		return authCode;
	}
	
}
