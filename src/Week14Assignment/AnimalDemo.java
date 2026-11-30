package Week14Assignment;

public class AnimalDemo {

	public static void main(String[] args) {
		Cat cat1 = new Cat("Cat", 4, 6, "Sleeping", "Fluffy", "Orange");
        Cat cat2 = new Cat("Cat", 2, 3, "Eating", "Midnight", "Black");
        cat1.crawl();
        cat2.eat();
//
////		Shape shape3 = new Shape(); // this is an abstract so it cannot be instantiated
//		Shape shape3 = new Square(10);
//		((Square) shape3).setSide(15); // down casting of the shape to a square
//		shape3.displayName();
//		shape3.displayArea();
		
		// down casting // shape => square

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