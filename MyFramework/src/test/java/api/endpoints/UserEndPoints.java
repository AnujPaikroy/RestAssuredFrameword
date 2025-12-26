package api.endpoints;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.io.File;

import api.payload.UserPojo;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class UserEndPoints {
	
	/**
	 * This method is used to create user in the server
	 * @param payload
	 * @return
	 */
	public static Response createUser(UserPojo payload) {
		Response response = given()
		   .contentType(ContentType.JSON)
		   .accept(ContentType.JSON)
		   .body(payload).
	    when()
	       .post(Routes.post_user);
		
		return response;
	}
	
	public static Response createUser(File payload) {
		Response response = given()
		   .contentType(ContentType.JSON)
		   .accept(ContentType.JSON)
		   .body(payload).
	    when()
	       .post(Routes.post_user);
		
		return response;
	}
	
	public static Response readUser(String userName) {
		Response resposne = given()
			.pathParam("username", userName)
		.when()
			.get(Routes.get_user);
		
		return resposne;
	}
	
	public static Response updateUser(String userName,UserPojo payload) {
		Response resposne = given()
		   .contentType(ContentType.JSON)
		   .accept(ContentType.JSON)
		   .pathParam("username", userName)
		   .body(payload)
		   
		.when()
		   .put(Routes.update_user);
		
		return resposne;
		   
	}
	
	public static Response updateUser(String userName,File payload) {
		File mypayload = new File("/testData/users.json");
		Response resposne = given()
		   .contentType(ContentType.JSON)
		   .accept(ContentType.JSON)
		   .pathParam("username", userName)
		   .body(mypayload)
		   
		.when()
		   .put(Routes.update_user);
		
		return resposne;
		   
	}
	
	public static Response deleteUser(String userName) {
		Response resposne = given()
		   .pathParam("username", userName)
		.when()
		   .delete(Routes.delete_user);
		
		return resposne;
	}
	
}
