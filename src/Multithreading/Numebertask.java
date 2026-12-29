package Multithreading;

class NumberTask implements Runnable{
	public void run() {
		for(int i=1; i<=5;i++) {
			System.out.println(Thread.currentThread()+":"+i);
		}
	}
}

public class Numebertask {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
         Thread t1= new Thread(new NumberTask(), "Thread-1");
         Thread t2= new Thread(new NumberTask(),"Thread-2");
         t1.start();
         t2.start();
         
	}

}
