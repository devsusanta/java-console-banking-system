package Random;
import java.util.Scanner;

  public class Pattern {

  public static void main(String[] args) {
    int row;
    int col;
    Scanner scanner = new Scanner(System.in);
    System.out.print("Enter no of row: ");
    row = scanner.nextInt();
    System.out.print("Enter no of column: ");
    col = scanner.nextInt();

    for(int i = 0; i < row; i++) {
      System.out.print("\n");
    for(int j = 0; j < col; j++) {
      System.out.print("* ");
    }

  }

    scanner.close();
  }

void firstPattern() {
  
}}


