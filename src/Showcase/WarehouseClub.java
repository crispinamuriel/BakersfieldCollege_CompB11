package Showcase;

/**
 * File Name: WarehouseClub.java
 * Author: @author Crispina Muriel
 * Course: COMPB11 - 73478
 * Date: December 6, 2026
 * Description: Java program named WarehouseClub.java that
 * Represents an abstract membership-based warehouse club.
 * Defines fields and methods for membership and bulk product sales behaviors.
 *
 */
public abstract class WarehouseClub extends Business {
	/**
	 * Constructs a WarehouseClub object
	 * @param name - name of business
	 * @param location - location of business
	 * @param acceptsEBT - whether business accepts EBT
	 * @param open - whether business is open
	 */
	public WarehouseClub(String name, String location, boolean acceptsEBT, boolean open) {
		super(name, location, acceptsEBT, open);
	}
	// sell a membership
	public abstract void sellMembership(double membershipFee);
	public abstract void sale(String item);
	
}
