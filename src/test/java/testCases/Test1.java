package testCases;

import static org.testng.Assert.assertEquals;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import endPoint.UserEndPoint;
import io.restassured.response.Response;
import payload.User;

public class Test1 {
	User po;
	@BeforeClass
	public void dataTest()
	{
		po = new User();
		po.setName("Test1");
		po.setJob("Job1");
	}
	
	@Test
	public void createUser()
	{
		Response res = 	UserEndPoint.createUser(po);
		res.then().log().all();
		Assert.assertEquals(res.statusCode(), 201);
	}
	
	@Test
	public void viewUser()
	{
		Response res = UserEndPoint.getUser(po.getId());
		
		
	}

}
