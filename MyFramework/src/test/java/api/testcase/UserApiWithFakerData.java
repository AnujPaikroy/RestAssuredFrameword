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

public class UserApiWithFakerData {
	
	UserPojo userPayload;
	Faker faker;
	
	@BeforeClass
	public void setUpPayload() {
		
		userPayload = new UserPojo();
		faker = new Faker();
		
		userPayload.setId(faker.idNumber().hashCode());
		userPayload.setUsername(faker.name().username());
		userPayload.setFirstName(faker.name().firstName());
		userPayload.setLastName(faker.name().lastName());
		userPayload.setEmail(faker.internet().safeEmailAddress());
		userPayload.setPassword(faker.internet().password());
		userPayload.setPhone(faker.phoneNumber().cellPhone());
		userPayload.setUserStatus(faker.idNumber().hashCode());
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
		String updatedPhone = faker.phoneNumber().cellPhone();
		userPayload.setPhone(updatedPhone);
		Response response = UserEndPoints.updateUser(this.userPayload.getUsername(), userPayload);

		Assert.assertEquals(response.getStatusCode(), HttpStatus.SC_OK);
		Response getResponse = UserEndPoints.readUser(this.userPayload.getUsername());

		getResponse.then().statusCode(200).body("phone", equalTo(updatedPhone));
	}
	
	@Test(priority = 4)
	public void DeleteUser() {
		Response response = UserEndPoints.deleteUser(this.userPayload.getUsername());
		Assert.assertEquals(response.getStatusCode(), 200);
	}

}
