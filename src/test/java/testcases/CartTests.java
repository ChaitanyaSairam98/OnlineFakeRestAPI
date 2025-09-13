package testcases;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import payloads.Payload;
import pojo.Cart;
import routes.Routes;
import utils.ConfigReader;

import static io.restassured.RestAssured.given;
import static org.hamcrest.MatcherAssert.*;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

import java.util.List;

public class CartTests extends BaseClass {
	@Test
	public void GetAllCarts() {
		given()
		.when()
		  .get(Routes.GET_ALL_CARTITEMS)
		.then()
		  .statusCode(200)
		  .body("size()", greaterThan(0));
	}
	@Test
	public void GetCartByID() {
		
		int cartID= ConfigReader.getIntProperty("cartId");
		given()
		  .pathParam("id", cartID)
		.when()
		  .get(Routes.GET_CART_BY_ID)
		.then()
		  .statusCode(200)
		  .body("id", equalTo(cartID));
		
	}
	@Test
	public void GetLimitedCarts() {
		
		int limit = ConfigReader.getIntProperty("limit");
		given()
		  .pathParam("limit", limit)
		.when()
		  .get(Routes.GET_LIMITED_CARTS)
		.then()
		  .statusCode(200)
		  .body("size()", equalTo(limit));
		
	}
	@Test
	public void GetSortedCartsDesc() {
		
		Response response =given()
		  .pathParam("order", "desc")
		.when()
		  .get(Routes.GET_CARTITEMS_SORTED)
		.then()
		  .statusCode(200)
		  .extract().response();
		List<Integer> cartIds = response.jsonPath().getList("id", Integer.class);
		assertThat(testDescendingOrder(cartIds), is(true));
	}
	@Test
	public void GetSortedCartsAsc() {
		Response response =given()
		  .pathParam("order", "asc")
		.when()
		  .get(Routes.GET_CARTITEMS_SORTED)
		.then()
		  .statusCode(200)
		  .extract().response();
		List<Integer> cartIds = response.jsonPath().getList("id", Integer.class);
		assertThat(testAscendingOrder(cartIds), is(true));
	}
	@Test
	public void GetCartByUserID() {
		
		int userID= ConfigReader.getIntProperty("userId");
		given()
		  .pathParam("userId", userID)
		.when()
		  .get(Routes.GET_CARTS_BY_USER)
		.then()
		  .statusCode(200)
		  .body("userId", everyItem(equalTo(userID)));
	}
	@Test
	public void GetCartItemsInDateRange() {
		String startDate= ConfigReader.getProperty("startdate");
		String endDate= ConfigReader.getProperty("enddate");
		Response response = given()
		  .pathParam("startDate", startDate)
		  .pathParam("endDate", endDate)
		.when()
		  .get(Routes.GET_CARTITEMS_IN_DATERANGE)
		.then()
		  .statusCode(200)
		  .extract().response();
		List<String> cartDates = response.jsonPath().getList("date");
		assertThat(validateCartDatesWithInDateRange(cartDates,startDate,endDate),is(true));
	}
	@Test
	public void GetUserCartItemsInDateRange() {
		int userID= ConfigReader.getIntProperty("userId");
		String startDate= ConfigReader.getProperty("startdate");
		String endDate= ConfigReader.getProperty("enddate");
		Response response = given()
		  .pathParam("id", userID)
		  .pathParam("startDate", startDate)
		  .pathParam("endDate", endDate)
		.when()
		  .get(Routes.GET_USER_CARTITEMS_IN_DATERANGE)
		.then()
		  .statusCode(200)
		  .extract().response();
		List<String> cartDates = response.jsonPath().getList("date");
		assertThat(validateCartDatesWithInDateRange(cartDates,startDate,endDate),is(true));
	}
	@Test
	public void AddNewCart() {
		int userID= ConfigReader.getIntProperty("userId");
		Cart createCart = Payload.cartPayload(userID);
		
		given()
		  .contentType(ContentType.JSON)
		  .body(createCart)
		.when()
		  .post(Routes.ADD_NEW_CART)
		.then()
		  .statusCode(201)
		  .body("id", notNullValue())
		  .body("userId", notNullValue())
		  .body("products.size()", greaterThan(0))
		  .log().body();
	}
	@Test
	public void testUpdateCart() {
		int cartID= ConfigReader.getIntProperty("userId");
		Cart updateCart = Payload.cartPayload(cartID);
		given()
		  .pathParam("id", cartID)
		  .contentType(ContentType.JSON)
		  .body(updateCart)
		.when()
		  .put(Routes.UPDATE_CART)
		.then()
		  .statusCode(200)
		  .body("id", equalTo(cartID))
		  .body("userId", notNullValue())
		  .body("products.size()", greaterThan(0))
		  .log().body();
	}
	@Test
	public void testDeleteCart() {
		int userID= ConfigReader.getIntProperty("userId");
		given()
		  .pathParam("id", userID)
		.when()
		  .delete(Routes.DELETE_CART)
		.then()
		  .statusCode(200);
	}
	
	
	
}
