package Random;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;


public class Palindrome {

  public void checkPalindrome(int n) {
    int div;
    int ans = 0;
    int temp = n;
    while(n>0) {
      div = n % 10;
      n = n/10;
      ans = ans * 10 + div;
      
    }
    if(ans == temp) {
      System.out.println(temp + " is a palindorm no.");
    }
    else {
      System.out.println(temp + " is not a palindorm no.");
    }
  }

  public void frequencyOfCharacter(String str) {
    Map<Character, Integer> map = new HashMap<>();
    
    for(char ch: str.toCharArray()) {
      map.put(ch, map.getOrDefault(ch, 0) + 1);
    }

    System.out.println(map);
    
  }

  public void secondLargest() {
    int[] array = {2,4,8,1,6,4,2,1,5};
    int largest = Integer.MIN_VALUE;
    int secondLargest = Integer.MIN_VALUE;

    for(int num :array) {
      if(num > largest) {
         secondLargest = largest;
         largest = num;
      }
      else if(num > secondLargest && num != largest) {
        secondLargest = num;
      }
    }
    System.out.println(secondLargest);
  }
  public static void main(String[] args) {
    Palindrome p = new Palindrome();
    Scanner scanner  = new Scanner(System.in);
    System.out.print("Enter a no to check it is palindrome or not :: ");
    int a = scanner.nextInt();

    p.checkPalindrome(a);

    p.frequencyOfCharacter("apple");
    p.secondLargest();
    scanner.close();
  }
}