package ThreadsAndException;
public class ThreadsCreation {

	public static void main(String[] args) {
		myThread t1=new myThread();
		t1.start();
		Thread t2= new Thread(new myRunnable());
		t2.start();
		}
}
   class myThread extends Thread {
	   public void run() {
		   System.out.println("My Thread");
	   }
   }
   class myRunnable implements Runnable{
	   public void run() {
		   System.out.println("My Runnable");
	   }
   }
	



