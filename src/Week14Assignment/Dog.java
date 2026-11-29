package Week14Assignment;

public class Dog extends Mammal{

	public Dog() {
		// TODO Auto-generated constructor stub
	}

	@Override
	public void run() {
		System.out.println("The dog runs.");
		
	}


	@Override
	public void crawl() {
		System.out.println("The dog crawls.");
		
	}

	@Override
	public void swim() {
		System.out.println("The dog swims.");
		
	}

	@Override
	public void move() {
		System.out.println("The dog moves.");
		
	}

	@Override
	public void eat() {
		System.out.println("The dog eats.");
		
	}

	@Override
	public void sleep() {
		System.out.println("The dog sleeps.");
		
	}

	@Override
	public void makeSound() {
		System.out.println("Woof.");
		
	}

	@Override
	public void getStatus() {
		System.out.println("The dog's status is: " + getStatus());
		
	}

	@Override
	public void setStatus() {
		// TODO Auto-generated method stub
		
	}

}
/* These bottom level classes, such as Dog, will have to implement the methods (overriding
the methods) and maybe adding new methods, such as plyFetch(), bark(), and maybe
some instance variables.*/
