package Showcase;
import java.util.Scanner;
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
	private static final boolean TRUE = true;
//	private static final boolean FALSE = false;
	

	public static void main(String[] args) {
		System.out.println("-----Businesses-----");
		Costco costco1 = new Costco("Costco Wholesale", "3800 Rosedale Hwy", TRUE, TRUE);
		Business.addEBTBusiness(costco1);

		Business.displayEBTBusinesses();
		
		// begin logic for scanner AND user console menu
		
		int userChoice = 1;
		Scanner in = new Scanner(System.in);
		System.out.println();
		
		while (userChoice != 0) {
			// menu
			System.out.println("PRESS 1 to add a new business");
			System.out.println("PRESS 2 to display all buissinesses accepting EBT as payment");
			System.out.println("PRESS 0 to exit program");
			System.out.println("Waiting for your command...");
			
			userChoice = in.nextInt();
			in.nextLine();
			
			
			// user wants to add a new business
			if(userChoice == 1) {
				userChoice = 1;
			}
			
			// user wants to display all businesses
			if(userChoice == 2) {
				userChoice = 2;
			}
			// user wants to exit
			if(userChoice == 1) {
				userChoice = 0;
			}
			
			

		}
		in.close();
	}

}
