package Showcase;
import java.util.ArrayList;
/**
 * File Name: Business.java
 * Author: @author Crispina Muriel
 * Course: COMPB11 - 73478
 * Date: December 6, 2026
 * Description: Java program named Business.java that
 * Maintains a shared collection of businesses that accept EBT,
 * represents an abstract business and defines common
 * characteristics and behaviors for all business subclasses.
 *
 */
public abstract class Business {
	// instance variables
	private String name;
	private String location;
	private boolean acceptsEBT;
	
	// static varaibles
	private static ArrayList<Business> ebtBusinesses = new ArrayList<>();
    
	// constructor
	public Business(String name, String location, boolean acceptsEBT) {
		this.name = name;
		this.location = location;
		this.acceptsEBT = acceptsEBT;
		
	}
	
	// abstract methods
	public abstract void open();
	public abstract void close();
	public abstract void sale();

	// methods
	public String getName() {
		return name;
	}
	public String getLocation() {
		return location;
	}
}
