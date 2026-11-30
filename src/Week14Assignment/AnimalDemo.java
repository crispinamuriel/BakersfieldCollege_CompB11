package Week14Assignment;
/**
 * File Name: AnimalDemo.java
 * Author: @author Crispina Muriel
 * Course: COMPB11 - 73478
 * Date: November 29, 2026
 * Description: Java program named AnimalDemo.java that contains
 * the main() method and demonstrates the functionality of the
 * Cat, Dog, Parrot, and Turtle classes.
 */

public class AnimalDemo {

	public static void main(String[] args) {
		Cat cat1 = new Cat("Cat", 4, 6, "Sleeping", "Fluffy", "Orange");
        Cat cat2 = new Cat("Cat", 2, 3, "Eating", "Midnight", "Black");
        cat1.crawl();
        cat2.eat();
        cat1.makeSound();
        
        Dog dog1 = new Dog("Dog", 1, 3, "Running", "Buddy", "Tan");
        System.out.println(dog1.getStatus());
        dog1.crawl();
        dog1.makeSound();
        
        Parrot parrot1 = new Parrot("Parrot", 2, 1, "Flying", "Paco", "Green and Orange.");
        System.out.println(parrot1.getColor());
        parrot1.eat();
        parrot1.makeSound();
        
        Turtle turtle1 = new Turtle("Turtle", 1, 2, "Swimming", "Charlie", "Green");
        System.out.println(turtle1.getAge());
        turtle1.makeSound();

	}

}