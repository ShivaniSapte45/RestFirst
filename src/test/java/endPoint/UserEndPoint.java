package endPoint;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import payload.User;

public class UserEndPoint {
	
	public static Response createUser(User payload)
	{
		Response resp = 
				given()
				.header("x-api-key","reqres-free-v1")
				.contentType(ContentType.JSON)
				.accept(ContentType.JSON)
				.body(payload)
			.when()
			.post(Routes.post_data);
		return resp;
				
	}
	
	public static Response getUser(String userId)
	{
		Response resp = 
				given()
				.header("x-api-key","reqres-free-v1")
			.when()
				.get(Routes.get_data);
		return resp;
	}
	
	public static Response updateUser(User payload, String userId)
	{
		Response resp = 
				given()
				.header("x-api-key","reqres-free-v1")
				.contentType(ContentType.JSON)
				.accept(ContentType.JSON)
				.body(payload)
			.when()
			.post(Routes.update_data);
		return resp;
	}
	
	public static Response deleteUser(String userId)
	{
		Response resp = 
			given()
				.header("x-api-key","reqres-free-v1")
			.when()
			.post(Routes.delete_data);
		return resp;
	}
	
	

}
