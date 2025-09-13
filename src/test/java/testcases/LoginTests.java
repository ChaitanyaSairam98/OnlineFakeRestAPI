package testcases;
import utils.ConfigReader;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import payloads.Payload;
import pojo.Login;
import routes.Routes;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class LoginTests extends BaseClass{
	@Test
	public void invalidLoginTest() {
		Login newLogin = Payload.loginPayload();
		given()
		  .contentType(ContentType.JSON)
		  .body(newLogin)
		.when()
		  .post(Routes.Auth_Login)
		.then()
		   .statusCode(401)
		   .log().body()
		   .body(equalTo("username or password is incorrect"));
	}
	@Test
	public void validLoginTest() {
		String username = ConfigReader.getProperty("username");
		String password = ConfigReader.getProperty("password");
		Login login = new Login(username,password);
		given()
		  .contentType(ContentType.JSON)
		  .body(login)
		.when()
		  .post(Routes.Auth_Login)
		.then()
		   .log().body()
		   .body("token", notNullValue());
	
	}

}
