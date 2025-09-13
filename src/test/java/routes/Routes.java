package routes;

public class Routes {
	
	public static final String BASE_URL = "https://fakestoreapi.com/";
	
	//products
	public static final String GET_ALL_PRODUCTS = " /products";
	public static final String GET_PRODUCT_BY_ID = "/products/{id}";
	public static final String GET_LIMITED_PRODUCTS= "/products?limit={limit}";
	public static final String GET_PRODUCTS_SORTED= "/products?sort={order}";
	public static final String GET_PRODUCT_CATEGORIES= "/products/categories";
	public static final String GET_PRODUCT_BY_CATEGORY= "/products/category/{category}";
	public static final String CREATE_PRODUCT = " /products";
	public static final String UPDATE_PRODUCT = "/products/{id}";
	public static final String PARTIAL_UPDATE = "/products/{id}";
	public static final String DELETE_PRODUCT = "/products/{id}";
	//carts
	public static final String GET_ALL_CARTITEMS = "/carts";
	public static final String GET_CART_BY_ID = "/carts/{id}";
	public static final String GET_LIMITED_CARTS = "/carts?limit={limit}";
	public static final String GET_CARTITEMS_SORTED = "/carts?sort={order}";
	public static final String GET_CARTS_BY_USER = "/carts/user/{userId}";
	public static final String GET_CARTITEMS_IN_DATERANGE = "/carts?startDate={startDate}&endDate={endDate}";
	public static final String GET_USER_CARTITEMS_IN_DATERANGE = "/carts/user/{id}?startdate={startDate}&endDate={endDate}";
	public static final String ADD_NEW_CART = "/carts";
	public static final String UPDATE_CART = " /carts/{id}";
	public static final String PARTIALUPDATE_CART = " /carts/{id}";
	public static final String DELETE_CART = " /carts/{id}";
	//User Module
	public static final String GET_DETAILS_BY_USERID = "/users/{id}";
	public static final String GET_ALL_USERS = "/users";
	public static final String GET_LIMITED_USERS= "/users?limit={limit}";
	public static final String GET_USERS_SORTED= "/users?sort={order}";
	public static final String ADD_NEW_USER = "/users";
	public static final String UPDATE_USER = "/users/{id}";
	public static final String PARTIALLY_UPDATE_USER = "/users/{id}";
	public static final String DELETE_USER = "/users/{id}";
	
	//login
	public static final String Auth_Login = "/auth/login";
	
	
	
	
	

}
