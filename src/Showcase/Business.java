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
    
    /**
     * Constructs a business with abstract fields and methods.
     *
     * @param name - String, the name of the business
     * @param location - String, the location of the business
     * @param acceptsEBT - boolean, true if business accepts EBT
     * @param open - boolean, true if the business is currently open
     */
	public Business(String name, String location, boolean acceptsEBT, boolean open) {
		this.name = name;
		this.location = location;
		this.acceptsEBT = acceptsEBT;
		this.open = open;
		
	}
	
	// abstract methods
	public abstract void open();
	public abstract void close();
    /**
     * sale - announces a sale on a specified item
     *
     * @param item - string, the item that is on sale
     */
	public abstract void sale(String item);

	// methods
    /**
     * getName - gets the name of the business
     *
     * @return the name of the business
     */
	public String getName() {
		return name;
	}
	public String getLocation() {
		return location;
	}
    /**
     * setLocation - updates the location of the business
     *
     * @param location - String, the new location of the business
     */
	public void setLocation(String location) {
		this.location = location;
	}
    /**
     * getAcceptsEBT - determines whether business accepts EBT
     *
     * @return true if the business accepts EBT, false otherwise
     */
	public boolean getAcceptsEBT() {
		return acceptsEBT;
	}
    /**
     * setAcceptEBt - updates whether the business accepts EBT
     *
     * @param acceptsEBT - boolean, true if the business accepts EBT,
     * false otherwise
     */
	public void setAcceptEBT (boolean acceptsEBT) {
		this.acceptsEBT = acceptsEBT;
	}
    /**
     * isOpen - determines whether the business is currently open
     *
     * @return boolean, true if the business is open, false otherwise
     */
	public boolean isOpen() {
		return this.open;
	}
    /**
     * setOpen - updates the open status of the business
     *
     * @param open - boolean, true if business is open,
     * false if closed
     */
	protected void setOpen(boolean open) {
		this.open = open;
	}
    /**
     * addEBTBusiness - array method to add business to the shared ArrayList business accepts EBT
     *
     * @param business - the business object to add to the ArrayList
     */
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
	
    /**
     * getEBTBusinesses - returns a copy of the ArrayList of businesses that accept EBT as payment
     *
     * @return ArrayList - returns a new ArrayList containing a copy of the businesses that accept EBT
     */
	public static ArrayList<Business> getEBTBusinesses() {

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
