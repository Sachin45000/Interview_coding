package Abstraction;

abstract class Shape{
	abstract double area();
}
class Circle extends Shape{
	double radius=5;
	
	double area() {
		return Math.PI*radius*radius;
	}
}

class Rectangle extends Shape{
	double l=10;
	double w=10;
	
	double area() {
		return l*w;
	}
}

public class FirstProgram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Shape s1= new Circle();
		Shape r1= new Rectangle();
		System.out.println(s1.area());
		System.out.println(r1.area());

	}

}
