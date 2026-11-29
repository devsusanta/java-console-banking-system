package Random;
import Add.CalculatorA;
public class Calculator {
  public static void main(String[] args) {
    CalculatorA cal = new CalculatorA();
    int result = cal.add(6,8);
    System.out.println(result);

    CalculatorA sub1 = new CalculatorA();
    int result1 = sub1.sub(8,7);
    System.out.println(result1);

    CalculatorA mul1 = new CalculatorA();
    double result2 = mul1.Multi(8, 9);
    System.out.println(result2);

    CalculatorA div2 = new CalculatorA();
    double result3 = div2.div(785, 25);
    System.out.println(result3);

    
  }
}


  