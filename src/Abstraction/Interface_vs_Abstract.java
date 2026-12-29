package Abstraction;

interface Payment{
	void pay();
}

class CreditcardPayment implements Payment{
	public void pay() {
		System.out.println("payment done using credit card");
	}
	
}
class UPI implements Payment{
	public void pay() {
		System.out.println("payment done suing upi");
	}
}

public class Interface_vs_Abstract {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Payment p = new CreditcardPayment();
		Payment u= new UPI();
		p.pay();
		p.pay();

	}

}
