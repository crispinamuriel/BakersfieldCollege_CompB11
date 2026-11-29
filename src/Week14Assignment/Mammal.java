package Week14Assignment;

public abstract class Mammal extends Animal {

	public Mammal(String name, int age, int weight, String status, String petName, String color) {
		super(name, age, weight, status, petName, color);
	}

	public abstract void run();
	public abstract void fly(); // bats can fly
	public abstract void crawl();
	public abstract void swim();
	/*  
	 * 
	 * Mammal class, may have new methods, such as jump(),
		run(), fly(), crawl(), or swim(), depending on the subclass, and maybe some instance
		variables.*/

}
