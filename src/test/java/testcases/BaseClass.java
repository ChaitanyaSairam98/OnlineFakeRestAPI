package testcases;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.testng.annotations.BeforeClass;

import io.restassured.RestAssured;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import routes.Routes;
import utils.ConfigReader;

public class BaseClass {
	
	ConfigReader configReader;
	RequestLoggingFilter requestLoggingFilter;
	ResponseLoggingFilter responseLoggingFilter;
	@BeforeClass
	public void setup() throws FileNotFoundException, IOException{
	   RestAssured.baseURI = Routes.BASE_URL;
	   configReader =new ConfigReader();
	  // Setup filters for logging
	   FileOutputStream fos = new FileOutputStream(".\\logs\\test_logging.txt");
	   PrintStream log = new PrintStream(fos, true);
	   requestLoggingFilter = new RequestLoggingFilter(log);
	   responseLoggingFilter = new ResponseLoggingFilter(log);

	   RestAssured.filters(requestLoggingFilter, responseLoggingFilter);
		
	}
	    public boolean testDescendingOrder(List<Integer> List) {
	    	for(int i=0;i<List.size()-1;i++) {
	    		if(List.get(i)<List.get(i+1)) {
	    			return false;
	    		}
	    	}
	    	return true;
	    }
	    public boolean testAscendingOrder(List<Integer> List) {
	    	for(int i=0;i<List.size()-1;i++) {
	    		if(List.get(i)>List.get(i+1)) {
	    			return false;
	    		}
	    	}
	    	return true;
	    }
	    public static final DateTimeFormatter Formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
	    public boolean validateCartDatesWithInDateRange(List<String> cartDates, String startDate, String endDate ) {
			LocalDate start = LocalDate.parse(startDate, Formatter);
			LocalDate end = LocalDate.parse(endDate, Formatter);
			for(String dateTime:cartDates) {
				LocalDate cartdate =  LocalDate.parse(dateTime.substring(0,10),Formatter);
				if(cartdate.isBefore(start)||cartdate.isAfter(end)) {
					return false;
				}
			}
			return true;
		}

	    

}
