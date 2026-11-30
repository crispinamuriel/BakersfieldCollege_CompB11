package Week14Assignment;

/**
 * File Name: Mammal.java
 * Author: @author Crispina Muriel
 * Course: COMPB11 - 73478
 * Date: November 29, 2026
 * Description: Java program named Mammal.java that defines the
 * abstract Mammal class, extends the Animal class, and declares
 * additional abstract methods for running, crawling, and swimming
 * that must be implemented by its concrete subclasses.
 *
 */

public abstract class Mammal extends Animal {

	public abstract void run();
	public abstract void crawl();
	public abstract void swim();
}
