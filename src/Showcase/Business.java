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
	private boolean open;
	
	// static varaibles
	private static ArrayList<Business> ebtBusinesses = new ArrayList<>();
    
	// constructor
	public Business(String name, String location, boolean acceptsEBT, boolean open) {
		this.name = name;
		this.location = location;
		this.acceptsEBT = acceptsEBT;
		this.open = open;
		
	}
	
	// abstract methods
	public abstract void open();
	public abstract void close();
	public abstract void sale(String item);

	// methods
	public String getName() {
		return name;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}

	public boolean getAcceptsEBT() {
		return acceptsEBT;
	}
	// updates if business acceptsEBT
	public void setAcceptEBT (boolean acceptsEBT) {
		this.acceptsEBT = acceptsEBT;
	}
	public boolean isOpen() {
		return this.open;
	}
	protected void setOpen(boolean open) {
		this.open = open;
	}
	// array method to add EBT accepting business to array above
	public static void addEBTBusiness(Business business) {
		if(business.getAcceptsEBT()) {
			ebtBusinesses.add(business);
			System.out.println(business.getName() + " added to list of EBT accepting businesses!");
		}
	}
	public void sale() {
		System.out.println("We are having a sale.");
		
	}
	// TODO search array for business if that business is same remove
	public static void removeEBTBusiness(Business business) {
		
	}
	
	// @return a COPY of the EBT businesses ArrayList
	public static ArrayList<Business> getEBTBusinesses() {
//		for (Business business : ebtBusinesses) {
//		    System.out.println(business.getName());
//		}
		return new ArrayList<>(ebtBusinesses);
	}
	// @return size of EBT ArrayList
	public static int getEBTBussinessCount() {
		return ebtBusinesses.size();
	}
	// displays all businesses that accept EBT (SNAP/CalFresh food benefits)
	public static void displayEBTBusinesses() {
		System.out.println("-----All businesses that accept EBT-----");
		for(Business business: ebtBusinesses) {
			System.out.println(business.getName() + " - " + business.getLocation());
		}
	}
}
