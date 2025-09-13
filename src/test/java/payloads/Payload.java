package payloads;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Random;

import com.github.javafaker.Faker;

import pojo.Address;
import pojo.Cart;
import pojo.Cartproduct;
import pojo.Geolocation;
import pojo.Login;
import pojo.Name;
import pojo.Product;
import pojo.User;

public class Payload {
	private static final Faker faker = new Faker();
	private static final String categories[] = {"electronics", "jewelery", "men's clothing", "women's clothing"};
	private static Random random = new Random();
	
	
	
	//product
	public static Product productPayload(){
		String name = faker.commerce().productName();
		double price = Double.parseDouble(faker.commerce().price());
		String description = faker.lorem().sentence();
		String image = "https://i.pravatar.cc/100";
		String category = categories[random.nextInt(categories.length)];
		return new Product(name, price, description, image, category);
		
	}
	//user
	public static User userPayload(){
		String firstname = faker.name().firstName();
		String lastname = faker.name().lastName();
		String email = faker.internet().emailAddress() ;
		String username = faker.name().username();
	    String password = faker.internet().password() ;
		Name name = new Name(firstname, lastname);
		String city = faker.address().city();
		String street =faker.address().streetName();
		int number = random.nextInt(100);
		String zipcode = faker.address().zipCode() ;
		String lat = faker.address().latitude() ;
		String lng = faker.address().longitude();
		Geolocation geolocation = new Geolocation(lat,lng);
		Address address = new Address(city,street,number,zipcode,geolocation);
		String phone = faker.phoneNumber().cellPhone();
		User user = new User(email,username,password,name,address,phone);
		return user;
	}
	public static Cart cartPayload(int userId) {
		List<Cartproduct> products = new ArrayList<>();
		int productId = random.nextInt(100);
		int quantity = random.nextInt(10)+1;
		Cartproduct cartProduct = new Cartproduct(productId,quantity);
		products.add(cartProduct);
		//new Date()  ----> Returns date like  Wed Feb 19 13:17:45 IST 2025
        // We need to convert this to "yyyy-MM-dd" format in String 
		SimpleDateFormat outputFormat = new SimpleDateFormat("yyyy-MM-dd",Locale.ENGLISH);
		String date = outputFormat.format(new Date());
		return new Cart(userId,date,products);
	}
	public static Login loginPayload() {
		String username = faker.name().username();
		String password = faker.internet().password();
		Login login = new Login(username,password);
		return login;
	}
}
