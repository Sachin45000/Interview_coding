package Interfaces;

interface  Notification{
	default void send() {
		System.out.println("sending notifiaction..");
	}
}
class EmailNotification implements Notification{
	public void send() {
		System.out.println("Email has been send ");
	}
}

public class Default_method {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Notification n= new EmailNotification();
		n.send();
	}

}
