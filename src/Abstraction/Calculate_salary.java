package Abstraction;
abstract class Employee{
	abstract double salary();
}

class Manager extends Employee{
	double salary() {
		return 5000;
	}
}
class AM extends Employee{
	double salary() {
		return 40000;
	}
}

public class Calculate_salary {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee e= new Manager();
		Employee a= new AM();
		System.out.println(e.salary());
		a.salary();
	}

}
