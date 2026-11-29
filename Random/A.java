package Random;

  class A implements Practice1, InnerPractice1 {
    public void display() {
      System.out.println("Hello " + NAME);
    }

    public void displayFrnd() {
      System.out.println(NAME + FRND +" are best friends!");
    }

    public static void main(String[] args) {
      A a = new A();
      a.display();
      a.displayFrnd();
    }
}

