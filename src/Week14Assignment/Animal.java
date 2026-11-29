package Week14Assignment;
/**
 * File Name: Animal.java
 * Author: @author Crispina Muriel
 * Course: COMPB11 - 73478
 * Date: November 29, 2026
 * Description: Java program named Animal.java that defines the
 * abstract Animal class and establishes common characteristics
 * and behaviors for all animal subclasses.
 *
 */
public abstract class Animal {

	private String name; 
	private int age;
	private int weight;
	private String status;
	private String petName;
	private String color;
	
	public abstract void move();
	public abstract void eat();
	public abstract void sleep();
	public abstract void makeSound();
	public abstract void getStatus();
	public abstract void setStatus();
	
	/**
	 * Method setName() - sets the name of the animal
	 *
	 * @param newName the new name of the animal
	 */
	public void setName(String newName) {
		name = newName;
	}
	
	public void displayName() {
		System.out.println("Name: " + name);
	}

}
