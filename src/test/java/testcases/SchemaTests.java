package testcases;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import org.testng.annotations.Test;

import io.restassured.module.jsv.JsonSchemaValidator;
import routes.Routes;
import utils.ConfigReader;

public class SchemaTests extends BaseClass {
	@Test
	public void productSchemaTest() {
		int productId = ConfigReader.getIntProperty("productId");
		given()
		  .pathParam("id",productId )
		.when()
		  .get(Routes.GET_PRODUCT_BY_ID)
		.then()
		   .statusCode(200)
		   .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("ProductSchema.json"));
		
	}
	@Test
	public void userSchemaTest() {
		int ID = ConfigReader.getIntProperty("userId");
		given()
		  .pathParam("id",ID)
		.when()
		  .get(Routes.GET_DETAILS_BY_USERID)
		.then()
		   .statusCode(200)
		   .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("UserSchema.json"));	   
	}
	@Test
	public void cartSchemaTest() {
		
		int cartID= ConfigReader.getIntProperty("cartId");
		given()
		  .pathParam("id", cartID)
		.when()
		  .get(Routes.GET_CART_BY_ID)
		.then()
		  .statusCode(200)
		  .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("CartSchema.json"));
		
	}
	

}
