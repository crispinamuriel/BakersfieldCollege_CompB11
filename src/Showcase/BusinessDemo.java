package Showcase;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;
import java.util.InputMismatchException;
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
	
    /**
     * main() runs the business management program, reads business data
     * from a text file ebt.txt, and provides an interactive console menu
     * for adding and displaying businesses that accept EBT.
     *
     * @param args - array of arguments passed to the program
     * @throws FileNotFoundException if the ebt.txt file cannot be found
     */
	public static void main(String[] args) throws FileNotFoundException{
		System.out.println("-----Businesses-----");
		Costco costco1 = new Costco("Costco Wholesale", "3800 Rosedale Hwy", TRUE, TRUE);
		Business.addEBTBusiness(costco1);
		
		// use scanner to read EBT businesses file
		File inputFile = new File("ebt.txt");
		Scanner inFile = new Scanner(inputFile);
		
		//process file inside of while
		while(inFile.hasNextLine()) {
			// grab the next line
			String line = inFile.nextLine();
			System.out.println(line);
			
			// create array to hold each piece of business data
			String[] businessData = line.split(",");
			
			//save the data as variables
			String name = businessData[0];
			String location = businessData[1];
			boolean acceptsEBT = Boolean.parseBoolean(businessData[2]);
			boolean open = Boolean.parseBoolean(businessData[3]);
			
			//create Business with new data
			Business fileBisness = new Shop(name, location, acceptsEBT, open);
			// add file data to our program so user can see list
			Business.addEBTBusiness(fileBisness);
		}
		
		inFile.close();
		
		
		// begin logic for scanner AND user console menu
		
		int userChoice = 1;
		Scanner in = new Scanner(System.in);
		System.out.println();
		
		while (userChoice != 0) {
			// menu
			System.out.println("PRESS 1 to add a new EBT business");
			System.out.println("PRESS 2 to display all buissinesses accepting EBT as payment");
			System.out.println("PRESS 0 to exit program");
			System.out.println("Waiting for your command...");
			
			userChoice = in.nextInt();
			in.nextLine();
			
			
			// user wants to add a new business
			if(userChoice == 1) {
				userChoice = 1;
				System.out.println("Enter name of business:");
				String name = in.nextLine();
				System.out.println("Enter location of business:");
				String location = in.nextLine();
				
				System.out.println("Does " + name + " accept EBT as payment? (enter true or false)");
				boolean acceptsEBT = in.nextBoolean();
				// for now, the program only accepts user-created businesses that accepts EBT as payment. 
				if(!acceptsEBT) {
					System.out.println("Error: users can only add new business that accepts EBT!");
					break;
				}
				
				System.out.println("Is " + name + " currently open? (enter true or false)");
				boolean open = in.nextBoolean();
				Business userBusiness = new Shop(name, location, acceptsEBT, open);
				Business.addEBTBusiness(userBusiness);
				System.out.println();
			}
			
			// user wants to display all businesses
			if(userChoice == 2) {
				userChoice = 2;
				Business.displayEBTBusinesses();
				System.out.println();
			}
			// user wants to exit
			if(userChoice == 0) {
				userChoice = 0;
				System.out.println("Exiting..");
			}
			
			

		}
		in.close();
	}

}
