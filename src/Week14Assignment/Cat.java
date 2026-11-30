package Week14Assignment;
/**
 * File Name: Cat.java
 * Author: @author Crispina Muriel
 * Course: COMPB11 - 73478
 * Date: November 29, 2026
 * Description: Java program named Cat.java that defines the
 * Cat class, extends the Mammal class, and implements inherited
 * abstract methods.
 *
 */
public class Cat extends Mammal{

	public Cat(String name, int age, int weight, String status, String petName, String color) {
		this.name = name; 
		this.age = age;
		this.weight = weight;
		this.status = status;
		this.petName = petName;
		this.color = color;
		
	}


	@Override
	public void run() {
		System.out.println("The cat runs.");
		
	}


	@Override
	public void crawl() {
		System.out.println("The cat crawls.");
		
	}

	@Override
	public void swim() {
		System.out.println("The cat swims.");
		
	}

	@Override
	public void move() {
		System.out.println("The cat moves.");
		
	}

	@Override
	public void eat() {
		System.out.println("The cat eats.");
		
	}

	@Override
	public void sleep() {
		System.out.println("The cat sleeps.");
		
	}

	@Override
	public void makeSound() {
		System.out.println("Meow.");
		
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
