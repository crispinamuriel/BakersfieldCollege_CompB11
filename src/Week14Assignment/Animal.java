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

	/* The Animal top class contains a few abstract methods, for example:
	- move(),
	- eat(),
	- sleep(),
	- makeSound(),
	- getStatus(), and
	- setStatus().
*/
	private String name; // added to top level because every animal has a name!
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

/*
 * Week 13 - Programming Assignment (100 pts)
Inheritance Demo
Objective: Create a Class Hierarchy
You own these pets: a dog, a cat, a turtle, and a parrot. Create a class hierarchy starting
from Animal abstract class as shown in the diagram below.
The Animal top class contains a few abstract methods, for example:
- move(),
- eat(),
- sleep(),
- makeSound(),
- getStatus(), and
- setStatus().
The intermediate classes, such as Mammal class, may have new methods, such as jump(),
run(), fly(), crawl(), or swim(), depending on the subclass, and maybe some instance
variables.
These bottom level classes, such as Dog, will have to implement the methods (overriding
the methods) and maybe adding new methods, such as plyFetch(), bark(), and maybe
some instance variables.
Also, you will need to keep pets’ information. These could be, for example:
Animal
abstract
Mammal
Dog Cat
Reptile
Turtle
Bird
Parrot
- animal name (e.g. dog, cat),
- age (e.g. 3 years),
- weight (e.g. 15 lbs.), and
- status (e.g. eating, sleeping, moving, swimming, flying, crawling)
- pet name (e.g. Garfield),
- color,
- other specific details
Your task
From the diagram above, you will create multiple classes (9 in total including a Demo class)
implementing inheritance and polymorphism.
You do not need to go too deep and implement every detail, MAKE IT SIMPLE.
The purpose of the assignment is to show your understanding of inheritance and
polymorphism and the ability to implement them.
 * 
 * 
 * */