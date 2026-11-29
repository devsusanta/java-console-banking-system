package collectionpkg;

import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

public class QueueSample {
  public static void main(String[] args) {
    /*
    Queue<String> queue = new LinkedList<>();
    queue.add("Apple");
    queue.add("Orange");
    queue.add("Mango");
    queue.add("Litchi");

    System.out.println(queue.peek());

    for(String S: queue) {
      System.out.println(S);
    }
       */
    
    Queue<String> queue = new PriorityQueue<>();
    queue.add("Apple");
    queue.add("Orange");
    queue.add("Mango");
    queue.add("Litchi");

    System.out.println(queue.peek());
    for(String fruit: queue) {
      System.out.println(fruit);
    }
  }
}
