package Multithreading;

class Mythread extends Thread{
	public void run() {
		System.out.println("Thrad is runing");
	}
}
public class First_multithreading {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Mythread t= new Mythread();
		t.start();

	}

}
