package pojo;

import java.util.Date;
import java.util.List;

public class Cart {
	private int userId;
	private String date;
	private List<Cartproduct> products;
	public Cart(int userId, String date, List<Cartproduct> products) {
		super();
		this.userId = userId;
		this.date = date;
		this.products = products;
	}
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	public List<Cartproduct> getProducts() {
		return products;
	}
	public void setProducts(List<Cartproduct> products) {
		this.products = products;
	}
	
	
	

}
