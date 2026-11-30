package Week14Assignment;
/**
 * File Name: Turtle.java
 * Author: @author Crispina Muriel
 * Course: COMPB11 - 73478
 * Date: November 29, 2026
 * Description: Java program named Turtle.java that defines the
 * Turtle class, extends the Reptile class, and implements inherited
 * abstract methods.
 * This class also initializes and manages the turtle's information.
 */

public class Turtle extends Reptile{

	public Turtle(String name, int age, int weight, String status, String petName, String color) {
		this.name = name; 
		this.age = age;
		this.weight = weight;
		this.status = status;
		this.petName = petName;
		this.color = color;
		
	}

	@Override
	public void run() {
		System.out.println("The turtle runs.");
		
	}


	@Override
	public void crawl() {
		System.out.println("The turtle crawls.");
		
	}

	@Override
	public void swim() {
		System.out.println("The turtle swims.");
		
	}

	@Override
	public void move() {
		System.out.println("The turtle moves.");
		
	}

	@Override
	public void eat() {
		System.out.println("The turtle eats.");
		
	}

	@Override
	public void sleep() {
		System.out.println("The turtle sleeps.");
		
	}

	@Override
	public void makeSound() {
		System.out.println("Squeak.");
		
	}

	@Override
	public String getStatus() {
		return this.status;
	}

	@Override
	public void setStatus(String status) {
		this.status = status;
		
	}

}
