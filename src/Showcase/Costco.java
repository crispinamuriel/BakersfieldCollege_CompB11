package Showcase;

/**
 * File Name: Costco.java
 * Author: @author Crispina Muriel
 * Course: COMPB11 - 73478
 * Date: December 6, 2026
 * Description: Java program named Costco.java that
 * Represents a Costco warehouse club and implements
 * membership and bulk product sales behaviors. 
 * Holds a field called acceptsEBT which is a boolean.
 *
 */
public class Costco extends WarehouseClub{

	public Costco(String name, String location, boolean acceptsEBT, boolean open) {
		super(name,location, acceptsEBT, open);
	}

	@Override
	public void sellMembership(double membershipFee) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void open() {
		setOpen(true);
        System.out.println("Costco is now open!");
	}

	@Override
	public void close() {
        setOpen(false);
        System.out.println("Costco is now closed. ☠");
		
	}

	public void sale(String item) {
		System.out.println("Costco is having a warehouse sale on" + item);
	}

}
