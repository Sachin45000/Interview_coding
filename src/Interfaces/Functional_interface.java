package Interfaces;

@FunctionalInterface
interface Calculator{
	int add( int a, int b);
}

public class Functional_interface {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Calculator c=(a,b)-> a+b;
		System.out.println(c.add(10, 20));

	}

}
