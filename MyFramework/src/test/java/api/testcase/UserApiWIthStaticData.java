package api.testcase;

import java.io.File;
import org.apache.http.HttpStatus;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import static org.hamcrest.Matchers.equalTo;
import com.github.javafaker.Faker;
import api.endpoints.UserEndPoints;
import api.payload.UserPojo;
import io.restassured.response.Response;

public class UserApiWIthStaticData {
	
	UserPojo userPayload;
	
	@BeforeClass
	public void setUpPayload() {
		userPayload = new UserPojo();
		userPayload.setId(1);
		userPayload.setUsername("Abhishek");
		userPayload.setFirstName("Abhi");
		userPayload.setLastName("Paikroy");
		userPayload.setEmail("abhi.paikroy@gmail.com");
		userPayload.setPassword("Abhi@12345");
		userPayload.setPhone("1234567890");
		userPayload.setUserStatus(2);
	}
	
	
	@Test(priority = 1)
	public void createUser() {
		Response response = UserEndPoints.createUser(userPayload);
		Assert.assertEquals(response.getStatusCode(), HttpStatus.SC_OK);
	}

	@Test(priority = 2)
	public void getUser() {
		UserEndPoints.readUser(this.userPayload.getUsername()).then().statusCode(200);
	}

	@Test(priority = 3)
	public void UpdateUser() {

		userPayload.setId(1);
		userPayload.setUsername("Abhishek");
		userPayload.setFirstName("Abhi");
		userPayload.setLastName("Paikroy");
		userPayload.setEmail("abhi.paikroy@gmail.com");
		userPayload.setPassword("Abhi@12345");
		userPayload.setPhone("0987654321");
		userPayload.setUserStatus(2);
		
		Response response = UserEndPoints.updateUser(this.userPayload.getUsername(), userPayload);
		Assert.assertEquals(response.getStatusCode(), 200);
		
		Response getResponse = UserEndPoints.readUser(this.userPayload.getUsername());
		getResponse.then().body("phone", equalTo("0987654321"));
		Assert.assertEquals(response.getStatusCode(), 200);
	}
	
	@Test(priority = 4)
	public void DeleteUser() {
		Response response = UserEndPoints.deleteUser(this.userPayload.getUsername());
		Assert.assertEquals(response.getStatusCode(), 200);
	}

}
