package Interfaces;

interface Dog{
	void bark();
}
interface Cat{
	void meow();
}

class Animal implements Dog,Cat{
	public void bark() {
		System.out.println("dog is barking");
	}
	public void meow() {
		System.out.println("cat is meowing");
	}
}
public class Second_interface {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Animal a= new Animal();
		a.bark();
		a.meow();

	}

}
