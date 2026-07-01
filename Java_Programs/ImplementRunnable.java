//interface is introduced to threads because of multiple inheritance which is not supported in java
class Child implements Runnable {
  Thread ob;//Thread handle
private String title;

  Child(String title) {
    // Create a new, second thread
	this.title=title;
    ob = new Thread(this, this.title);//first parameter current parameter(This),second is name of Thread
    System.out.println("Child thread: " + ob);
    ob.start(); // Start the thread
  }

  // This is the entry point for the second thread.
  public void run() {
    try {
      for(int i = 5; i > 0; i--) {
        System.out.println("Child Thread: " + i);
        Thread.sleep(500);
      }
    } catch (InterruptedException e) {
      System.out.println("Child interrupted.");
    }
    System.out.println("Exiting child thread.");
  }
}

class ImplementRunnable {
  public static void main(String args[]) {
    //new Child(); //it i also instantiation but main thread will not wait for it to terminate because it has no name
    Runnable t1=new Child("t1");
    Runnable t2=new Child("t2");
    Runnable t3=new Child("t3");
    
    
    
    try {
      for(int i = 5; i > 0; i--) {
        System.out.println("Main Thread: " + i);
        Thread.sleep(500);
     }
    } catch (InterruptedException e) {
      System.out.println("Main thread interrupted.");
    }
    try {
		t1.ob.join();
		t2.ob.join();
		t3.ob.join();
	} catch (InterruptedException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
    System.out.println("Main thread exiting.");
  }
}
