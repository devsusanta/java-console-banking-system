package Random;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.Scanner;


abstract class Hello {

  void hi() {
    System.out.println("Namaste India");
  }

  abstract void life();

  
} 

class namaste extends Hello {
  void life() {
    System.out.println("Eat food");
  }
}

public class Practice {

  
  public static void main(String[] args) {

    Hello m = new namaste();
    m.life();
    

    /*

    String userValue;
    
    Scanner scanner = new Scanner(System.in);

    Random random = new Random();

    System.out.print("Enter your guess(Rock, Paper, Scissor): ");
    userValue = scanner.nextLine().toLowerCase();
    int a = random.nextInt(1,3);
    
    if(a == 1 && userValue.equals("rock")) {
      System.out.println("Computer guess ROCK!");
      System.out.println("DRAW");
    }
    else if(a == 1 && userValue.equals("paper")) {
      System.out.println("Computer guess ROCK!");
      System.out.println("WON");
    }
    else if(a == 1 && userValue.equals("scissor")) {
      System.out.println("Computer guess ROCK!");
      System.out.println("LOSE");
    }

    if(a == 2 && userValue.equals("rock")) {
      System.out.println("Computer guess PAPER!");
      System.out.println("LOSE");
    }
    else if(a == 2 && userValue.equals("paper")) {
      System.out.println("Computer guess PAPER!");
      System.out.println("DRAW");
    }
    else if(a == 2 && userValue.equals("scissor")) {
      System.out.println("Computer guess PAPER!");
      System.out.println("WON");
    }

    if(a == 3 && userValue.equals("rock")) {
      System.out.println("Computer guess SCISSOR!");
      System.out.println("WON");
    }
    else if(a == 3 && userValue.equals("paper")) {
      System.out.println("Computer guess SCISSOR!");
      System.out.println("LOSE");
    }
    else if(a == 3 && userValue.equals("scissor")) {
      System.out.println("Computer guess SCISSOR!");
      System.out.println("DRAW");
    }
    else if(!userValue.equals("scissor") && !userValue.equals("paper") && !userValue.equals("rock")) {
      System.out.println("INVALID INPUT!!");
    }

    scanner.close();
     */


    // int[] numbers = {1, 2, 3, 2, 4, 1, 5, 2};

    // Map<Integer, Integer> map = new HashMap<>();

    // for(int m : numbers) {
    //   map.put(m, map.getOrDefault(m, 0) + 1);
      
    // }
    
    // for(Map.Entry<Integer, Integer> entry : map.entrySet()) {
    //   System.out.println(entry);
    // }


    int[] numbers = {4, 2, 7, 2, 4, 9, 7, 4};

    Map<Integer, Integer> map = new HashMap<>();

    for(int num : numbers) {
      map.put(num, map.getOrDefault(num, 0) + 1);
    }

    for(Map.Entry<Integer, Integer> e : map.entrySet()) {
      System.out.println(e);
    }

    

  }
}