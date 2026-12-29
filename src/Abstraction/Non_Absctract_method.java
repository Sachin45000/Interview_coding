package Abstraction;

abstract class Bank{
	abstract int getInterestRate();
	
	void display() {
		System.out.println("welcome to back");
	}
}

class SBI extends Bank{
	int getInterestRate() {
		return 7;
	}
}
class BOB extends Bank{
	int getInterestRate() {
		return 8;
	}
}
class Unionbank extends Bank{
	int getInterestRate() {
		return 9;
	}
}

public class Non_Absctract_method {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Bank s= new SBI();
		Bank b= new BOB();
		Bank u= new Unionbank();
		System.out.println(s.getInterestRate());
		b.getInterestRate();
		u.getInterestRate();

	}

}
