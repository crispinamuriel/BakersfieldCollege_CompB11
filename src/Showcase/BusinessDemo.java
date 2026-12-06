package Showcase;
import java.util.ArrayList;
/**
 * File Name: BusinessDemo.java
 * Author: @author Crispina Muriel
 * Course: COMPB11 - 73478
 * Date: December 6, 2026
 * Description: Java program named BusinessDemo.java that
 * Demonstrates inheritance, polymorphism, encapsulation,
 * and the management of an ArrayList containing businesses
 * that accept EBT.
 *
 */
public class BusinessDemo {


	public static void main(String[] args) {
		System.out.println("-----Businesses-----");
		Costco costco1 = new Costco("Costco Wholesale", "3800 Rosedale Hwy", true, true);
		Business.addEBTBusiness(costco1);
		System.out.println("Name:" + costco1.getName());
		// TODO fix this so that it prints out businesses
		System.out.println(Business.getEBTBusinesses());
		Business.displayEBTBusinesses();
	}

}
