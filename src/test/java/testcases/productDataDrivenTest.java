package testcases;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import java.util.Map;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import pojo.Product;
import routes.Routes;

public class productDataDrivenTest extends BaseClass{
	
	@Test(dataProvider="jsonDataProvider",dataProviderClass=utils.DataProviders.class)
	public void testAddNewProducts(Map<String, String> data) {
		String title = data.get("title");
     	double price = Double.parseDouble(data.get("price")); 
     	String description = data.get("description");
     	String image = data.get("image");
     	String category = data.get("category");
     	
     	Product createproduct = new Product(title,price,description,image,category);
     	
		 int ID = given()
		  .contentType(ContentType.JSON)
		  .body(createproduct)
		.when()
		  .post(Routes.CREATE_PRODUCT)
		.then()
		   .statusCode(201)
		   .body("title", equalTo(createproduct.getTitle()))
		   .log().body()
		   .extract().jsonPath().getInt("id");
		System.out.println("Product ID======> "+ID);
		given()
		  .pathParam("id", ID)
		.when()
		  .put(Routes.DELETE_PRODUCT)
		.then()
		   .statusCode(200);
		System.out.println("Deleted Product ID======> "+ID);

	}
	  


}
