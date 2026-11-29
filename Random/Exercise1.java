package Random;

public class Exercise1 {
  public static void main(String[] args) {
    Exercise1 obj = new Exercise1();
    obj.greet();

    System.out.println("Sum = " + obj.add(20, 30));

    System.out.println(obj.checkEvenOdd(48));

    obj.square(12);

    obj.findMax(98, 98, 56);

    System.out.println(obj.factorial(25));

    System.out.println(printResult());
    
    
  }
  public void greet() {
    System.out.println("Welcome to Java Programming!");
  }

  int add(int a, int b) {
    return a+b;
  }

  String checkEvenOdd(int number) {
    String num = (number % 2 == 0) ? "Even" : "Odd";
    return number + " is " + num;
  }

  void square(int number) {
    int no = number * number;
    System.out.println("Square = " + no);
  }

  void findMax(int a, int b, int c) {
    if(a >= b && a >= c) {
      System.out.println("Maximum = " + a);
    }
    else if(b >= a && b >= c) {
      System.out.println("Maximum = " + b);
    }
    else {
      System.out.println("Maximum = " + c);
    }
  }
  long factorial(int num) {
    long mul = 1;
    for(int i = 1; i <= num; i++) {
      mul = mul * i;
    }
    return mul;
  }

  public static String printResult(){
        // Write your logic here to return expected patter as string
        String finalStr = "";
        for (int i=1;i<=4;i++){
            String s="";
            for(int j=1;j<=i;j++){
                s=s+"*";
            }
            finalStr = finalStr+s+"\n";
        }
        return finalStr;
    }

}
