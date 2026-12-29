package Abstraction;

abstract class Animal{
	Animal(){
		System.out.println("ther are so animal");
	}
	abstract void cry();
}
class Dog extends Animal{
	void cry() {
		System.out.println("Dog is barking");
	}
}
class Cat extends Animal{
	void cry() {
		System.out.println("meow");
	}
}


public class Constructorr {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Animal d= new Dog();
		Animal c= new Cat();
		d.cry();
		c.cry();
		
	}

}
