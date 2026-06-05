package com.FakeStore.API.POSTRequestTests;

import java.io.File;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import com.FakeStore.API.BaseFile.BaseTest;
import com.FakeStore.API.POSTAPIUtils.postRequestApiUtils;
import com.FakeStore.API.Routes.Endpoints;
import io.restassured.response.Response;

public class postUserInfoTest extends BaseTest{
	
	Response res;
	
	@BeforeClass
	public void getReponse() {
		res = postRequestApiUtils.postRequest(Endpoints.post_user_info, new File("src/test/resources/PostUserInfoFile/postUser.json"));
	}
	
	@Test(priority = 1)
	public void logResponse() {
		res.then().log().all();
	}
	
	@Test(priority = 2)
	public void validateResponseCode() {
		Assert.assertEquals(res.statusCode(), 201);
	}
}