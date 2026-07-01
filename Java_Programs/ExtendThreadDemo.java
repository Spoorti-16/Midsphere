
class ChildThread extends Thread{
	private String title;
	ChildThread(String title){
		super(title);
		this.title = title;
		System.out.println(this);
		start();// available already in Thread class : implicitly invoke run() method 
	}
	public void run() { // run is declared public in super class Thread
		try {
		for(int i=1;i<=5; i++) {
			System.out.println("Child thread :" + i);   // This pgm demonstrates that the program is suspended every 1 second  : from running to blocked : use sleep()
				Thread.sleep(500);
				
			}
		}catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}     //milli second : Sending process to the suspended state 
		}
	}


public class ExtendThreadDemo {
	public static void main(String[] args) {
		Thread t1 = new ChildThread("t1");
		Thread t2 = new ChildThread("t2");
		Thread t3 = new ChildThread("t3");
		
		Thread main = Thread.currentThread();
		System.out.println(main);
		try {
			for(int i=1;i<=5; i++) {
				//System.out.println(i); 
				System.out.println("Main thread :" + i);
				// This pgm demonstrates that the program is suspended every 1 second  : from running to blocked : use sleep()
					Thread.sleep(500);
				}
			}catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}   
			System.out.println("t1: " + t1.isAlive());
			System.out.println("t1: " + t2.isAlive());
			System.out.println("t1: " + t3.isAlive());
		   try {
			   t1.join();   // it is designed to throw interrupted exception 
		    t2.join();
		    t3.join();
		   }catch (InterruptedException ie) {
			   ie.printStackTrace();		  
			   }
		
	}
}