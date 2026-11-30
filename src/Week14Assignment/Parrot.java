package Week14Assignment;

public class Parrot extends Bird {

	public Parrot(String name, int age, int weight, String status, String petName, String color) {
		this.name = name; 
		this.age = age;
		this.weight = weight;
		this.status = status;
		this.petName = petName;
		this.color = color;
		
	}

	@Override
	public void run() {
		System.out.println("The parrot runs.");
		
	}


	@Override
	public void fly() {
		System.out.println("The parrot fly.");
		
	}

	@Override
	public void move() {
		System.out.println("The parrot moves.");
		
	}

	@Override
	public void eat() {
		System.out.println("The parrot eats.");
		
	}

	@Override
	public void sleep() {
		System.out.println("The parrot sleeps.");
		
	}

	@Override
	public void makeSound() {
		System.out.println("Squak! Polly want a cracker!");
		
	}

	@Override
	public String getStatus() {
		return this.status;
	}

	@Override
	public void setStatus(String status) {
		this.status = status;
		
	}

	@Override
	public void walk() {
		System.out.println("The parrot walks.");
		
	}

	@Override
	public void swim() {
		System.out.println("The parrot swims poorly.");
		
	}
}
