package com.infovision.framework.utils;

import static io.restassured.RestAssured.given;

import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class demo {
	private static final String TOKEN_URL = "https://demo.duendesoftware.com/connect/token";
	private static final String API_URL = "https://reqres.in/api/users";
	private static final String CLIENT_ID = "m2m";
	private static final String CLIENT_SECRET = "secret";
	private static final String SCOPE = "api";

	public static void main(String[] args) {
		String accessToken = getAccessToken();
		createUser(accessToken);
	}

	public static String getAccessToken() {
		Response tokenResponse = given()
				.contentType(ContentType.URLENC)
				.formParam("grant_type", "client_credentials")
				.formParam("client_id", CLIENT_ID)
				.formParam("client_secret", CLIENT_SECRET)
				.formParam("scope", SCOPE)
				.log().all()
				.post(TOKEN_URL)
				.then()
				.statusCode(200)
				.extract()
				.response();

		String accessToken = JsonPath.from(tokenResponse.asString()).getString("access_token");
		System.out.println("OAuth 2.0 access token received successfully.");
		return accessToken;
	}

    //chaining of api 
    //post - create user
    //get - retrieve user details
    //put - update user
    //get - verify user details updated
    //delete - delete user
    //delete again to verify deletion

	public static void createUser(String accessToken) {
		String requestBody = """
				{
				  \"name\": \"qa-engineer\",
				  \"job\": \"api-automation\"
				}
				""";

		Response apiResponse = given()
				.contentType(ContentType.JSON)
				.header("Authorization", "Bearer " + accessToken)
				.header("x-api-key", "reqres-free-v1")
				.body(requestBody)
				.log().all()
				.post(API_URL)
				.then()
				.statusCode(201)
				.extract()
				.response();

		System.out.println("Authenticated POST response:");
		System.out.println(apiResponse.asPrettyString());
	}
}
