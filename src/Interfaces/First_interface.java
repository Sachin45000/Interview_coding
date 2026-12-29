package Interfaces;
interface Vehicle{
	void start();
	
}
class Car implements Vehicle{
	public void start() {
		System.out.println("Car starts with key");
	}
}

public class First_interface {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Vehicle v= new Car();
		v.start();
	}

}
