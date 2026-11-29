package threadpkg;

public class MyThreadDifferentWay implements Runnable {

  @Override
  public void run() {
        try {
          System.out.println("Thread going to sleep :: " + Thread.currentThread().getName());
          Thread.sleep(10000);
          synchronized(this) {
            this.notifyAll();
          }
        } catch(InterruptedException e) {
          e.printStackTrace();
        }      
  }

  public void letsWait() {
    System.out.println(Thread.currentThread().getName() + " Thread Entered");
    synchronized(this) {
      try {
        wait();
      } catch (InterruptedException e) {
        e.printStackTrace();
      }
    }
    System.out.println(Thread.currentThread().getName() + " Thread Wake up");
  }

  public static void main(String[] args) {
    // System.out.println("My thread :: " + Thread.currentThread().getName());
    MyThreadDifferentWay obj = new MyThreadDifferentWay();
    Thread t1 = new Thread(obj);
    t1.setName("A");
    // Thread t2 = new Thread(obj);
    // t2.setName("B");
    // Thread t3 = new Thread(obj);
    // t3.setName("C");

    t1.start();
    obj.letsWait();    
    // t2.start();    
    // t3.start();
    
  }

}
