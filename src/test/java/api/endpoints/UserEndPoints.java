package api.endpoints;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;

import api.payload.User;
import io.restassured.http.ContentType;

//UserEndPoints
//Created to perform create,Read, Update,Delete requests the user API


public class UserEndPoints {
	
	public static Response createUser(User payload)
	{
		Response res=given()
			.contentType(ContentType.JSON)
			.accept(ContentType.JSON)
			.body(payload)
		.when()
			.post(routes.post_url);
		
		return res;
		
	}
	
	public static Response readUser(String username)
	{
		Response res=given()
			.pathParam("username", username)
		.when()
			.get(routes.get_url);
		
		return res;
		
	}
	
	public static Response updateUser(User payload,String username)
	{
		Response res=given()
			.contentType(ContentType.JSON)
			.accept(ContentType.JSON)
			.pathParam("username", username)
			.body(payload)
			
		.when()
			.put(routes.put_url);
		
		return res;
		
	}
	
	public static Response deleteUser(String username)
	{
		Response res=given()
			.pathParam("username", username)
		.when()
			.delete(routes.delete_url);
		
		return res;
		
	}
	
	
	

}
