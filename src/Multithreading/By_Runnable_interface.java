package Multithreading;

class Mytask implements Runnable{
	public void run() {
		System.out.println("thrad is running");
	}
}
public class By_Runnable_interface {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Thread t= new Thread(new Mytask());
		t.start();

	}

}
