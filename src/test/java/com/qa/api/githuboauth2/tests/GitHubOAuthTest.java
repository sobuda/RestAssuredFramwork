package com.qa.api.githuboauth2.tests;
import java.net.URI;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.restassured.RestAssured;

public class GitHubOAuthTest {
    public static void main(String[] args) throws Exception {
        String clientId = "Ov23lizqtxi5G5Rvw6Pa";
        String clientSecret = "049d8ca5569fd5597746c20ed7bd9d7333f99a62";
        String redirectUri = "https://example.com";

        String githubWeb = "https://" + "github.com";
        String githubApi = "https://" + "api." + "github.com";

        // 1. Open GitHub's /login/oauth/authorize endpoint in a browser
        WebDriver driver = new ChromeDriver();
        String authUrl = githubWeb + "/login/oauth/authorize?client_id=" + clientId
                + "&redirect_uri=" + redirectUri + "&scope=read:user";
        driver.get(authUrl);

        // 2. Log in (or pause here to log in manually if 2FA is enabled)
        driver.findElement(By.id("login_field")).sendKeys("sobuda");
        driver.findElement(By.id("password")).sendKeys("Levoit1!");
        driver.findElement(By.name("commit")).click();

        // 3. Wait for GitHub to redirect back to your redirect_uri with ?code=...
        new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.urlContains("code="));

        String redirectedUrl = driver.getCurrentUrl();
        driver.quit();

        // 4. Extract the 'code' query parameter from the redirect URL
        String query = new URI(redirectedUrl).getQuery();
        String authCode = null;
        for (String param : query.split("&")) {
            String[] pair = param.split("=");
            if (pair.length == 2 && "code".equals(pair[0])) {
                authCode = pair[1];
                break;
            }
        }

        // 5. Exchange the code for an access token via Rest Assured
        String accessToken = RestAssured.given()
                .baseUri(githubWeb)
                .header("Accept", "application/json") // Required so GitHub returns JSON
                .formParam("client_id", clientId)
                .formParam("client_secret", clientSecret)
                .formParam("code", authCode)
                .formParam("redirect_uri", redirectUri)
                .when()
                .post("/login/oauth/access_token")
                .then()
                .statusCode(200)
                .extract().path("access_token");
        
        System.out.println("Access Token: "+ accessToken);

        // 6. Call the protected GitHub /user endpoint
        RestAssured.given()
                .baseUri(githubApi)
                .header("Authorization", "Bearer " + accessToken)
                .when()
                .get("/user")
                .then()
                .statusCode(200)
                .log().body();
    }
}
