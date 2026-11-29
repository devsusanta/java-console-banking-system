package exceptionpkg;

public class ExceptionSample {
  public static void main(String[] args) {
    int userInput = 0;
    try {
      userInput  = Integer.parseInt("9");
      String[] fruits = {"Banana", "Mango", "Apple", "Guava"};
      System.out.println("Users Picked: " + fruits[userInput - 1]);

    } catch(NumberFormatException e) {
      System.out.println("Wrong input! Enter only numbers");
    } catch(ArrayIndexOutOfBoundsException e) {
      System.out.println("Enter no between 1-4");
    } catch(Exception e) {
      System.out.println("Something went wrong!");
    }
    
  }
}
