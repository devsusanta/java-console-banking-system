package threadpkg;

public class MyThread extends Thread{

  @Override
  public void run() {
    for(int i = 1; i <= 3; i++) {
      System.out.println("i Value is :: " + i);
    }
  }

  public static void main(String[] args) {
    MyThread thread = new MyThread();
    thread.start();
  }

}
