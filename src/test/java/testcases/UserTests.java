package testcases;
import static io.restassured.RestAssured.given;
import static org.hamcrest.MatcherAssert.*;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.is;

import java.util.List;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import payloads.Payload;

import pojo.User;
import routes.Routes;
import utils.ConfigReader;
public class UserTests extends BaseClass{
	
	@Test
	public void testGetAllUsers() {
		given()
		.when()
		  .get(Routes.GET_ALL_USERS)
		.then()
		   .statusCode(200)
		   .log().body()
		   .body("size()", greaterThan(0));
	}
	@Test
	public void testGetUserByID() {
		int ID = ConfigReader.getIntProperty("userId");
		given()
		  .pathParam("id",ID)
		.when()
		  .get(Routes.GET_DETAILS_BY_USERID)
		.then()
		   .statusCode(200)
		   .log().body();
	}
	@Test
	public void testGetLimitedsUsers() {
		int limit = ConfigReader.getIntProperty("limit");
		given()
		  .pathParam("limit",limit)
		.when()
		  .get(Routes.GET_LIMITED_USERS)
		.then()
		   .statusCode(200)
		   .log().body()
		   .body("size()", equalTo(3));
	}
	@Test
	public void testGetSortedUsersDESC() {
		
		Response response = given()
		  .pathParam("order","desc")
		.when()
		  .get(Routes.GET_USERS_SORTED)
		.then()
		   .statusCode(200)
		   .log().body()
		   .extract().response();
		List<Integer> userIds= response.jsonPath().getList("id", Integer.class);
		assertThat(testDescendingOrder(userIds), is(true));
		
	}
	@Test
	public void testGetSortedUsersASC() {
		
		Response response = given()
		  .pathParam("order","asc")
		.when()
		  .get(Routes.GET_USERS_SORTED)
		.then()
		   .statusCode(200)
		   .log().body()
		   .extract().response();
		List<Integer> userIds= response.jsonPath().getList("id", Integer.class);
		assertThat(testAscendingOrder(userIds), is(true));
		
	}
	@Test
    public void testCreateUser() {
    	User createUser = Payload.userPayload();
		int ID = given()
		  .contentType(ContentType.JSON)
		  .body(createUser)
		.when()
		  .post(Routes.ADD_NEW_USER)
		.then()
		   .statusCode(201)
		   .log().body()
		   .extract().jsonPath().getInt("id");
		System.out.println(ID);
	}
	@Test
    public void updateUser() {
		int ID = ConfigReader.getIntProperty("userId");
    	User updateUser = Payload.userPayload();
		given()
		  .pathParam("id",ID)
		  .contentType(ContentType.JSON)
		  .body(updateUser)
		.when()
		  .put(Routes.UPDATE_USER)
		.then()
		   .statusCode(200)
		   .log().body()
		   .body("email",equalTo(updateUser.getEmail()));
		System.out.println(ID);
	}
	@Test
    public void testDeleteUser() {
    	
    	int userid = ConfigReader.getIntProperty("userId");
		
		given()
		  .pathParam("id",userid )
		.when()
		  .put(Routes.DELETE_USER)
		.then()
		   .statusCode(200);
    }

}
