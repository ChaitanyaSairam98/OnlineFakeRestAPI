package testcases;

import pojo.Product;
import routes.Routes;
import utils.ConfigReader;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import payloads.Payload;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
import static org.hamcrest.MatcherAssert.assertThat;
import java.util.List;


public class ProductTests extends BaseClass {
	@Test
	public void testGetAllProducts() {
		given()
		
		.when()
		  .get(Routes.GET_ALL_PRODUCTS)
		.then()
		   .statusCode(200)
		   .body("size()", greaterThan(0))
		   .log().body();
		
	}
	
	@Test
	public void testGetProductByID() {
		int productId = ConfigReader.getIntProperty("productId");
		given()
		  .pathParam("id",productId )
		.when()
		  .get(Routes.GET_PRODUCT_BY_ID)
		.then()
		   .statusCode(200)
		   .log().body();
		
	}
	
	
	    @Test
		public void testGetLimitedProducts() {
	    	int limit = ConfigReader.getIntProperty("limit");
			given()
			  .pathParam("limit",limit )
			.when()
			  .get(Routes.GET_LIMITED_PRODUCTS)
			.then()
			   .statusCode(200)
			   .body("size()", equalTo(3))
			   .log().body();
			
		}
	    
	    @Test
		public void testSortedProductsInDescendingOrder() {
			
			Response response =given()
			  .pathParam("order","desc" )
			.when()
			  .get(Routes.GET_PRODUCTS_SORTED)
			.then()
			   .statusCode(200)
			   .extract().response();
			List<Integer> productIDs = response.jsonPath().getList("id", Integer.class);
			assertThat(testDescendingOrder(productIDs), is(true));
			
		}
	    
	    @Test
		public void testSortedProductsInAscendingOrder() {
			
			Response response =given()
			  .pathParam("order","asc" )
			.when()
			  .get(Routes.GET_PRODUCTS_SORTED)
			.then()
			   .statusCode(200)
			   .extract().response();
			List<Integer> productIDs = response.jsonPath().getList("id", Integer.class);
			assertThat(testAscendingOrder(productIDs), is(true));
			
		}
		@Test
        public void testGetProductsByCategories() {
			
			given()
			  //.pathParam("limit",5 )
			.when()
			  .get(Routes.GET_PRODUCT_CATEGORIES)
			.then()
			   .statusCode(200)
			   .body("size()", greaterThan(0))
			   .log().body();
			
		}
        
        @Test
        public void testGetProductByCategory() {
			
			given()
			  .pathParam("category","electronics" )
			.when()
			  .get(Routes.GET_PRODUCT_BY_CATEGORY)
			.then()
			   .statusCode(200)
			   .body("category",everyItem(notNullValue()))
			   .body("category",everyItem(equalTo("electronics")))
			   .log().body();
			
		}
        
        @Test
        public void testCreateProduct() {
        	Product createproduct = Payload.productPayload();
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
			System.out.println(ID);
		}
		
        @Test
        public void testupdateProduct() {
        	Product updateProduct = Payload.productPayload();
        	int productID = ConfigReader.getIntProperty("productId");
			
			given()
			  .contentType(ContentType.JSON)
			  .body(updateProduct)
			  .pathParam("id",productID )
			.when()
			  .put(Routes.UPDATE_PRODUCT)
			.then()
			   .statusCode(200)
			   .body("title", equalTo(updateProduct.getTitle()))
			   .log().body();
		}
        
        @Test
        public void testDeleteProduct() {
        	
        	int productID = ConfigReader.getIntProperty("productId");
			
			given()
			  .pathParam("id",productID )
			.when()
			  .put(Routes.DELETE_PRODUCT)
			.then()
			   .statusCode(200);
        }
	   
	

}
