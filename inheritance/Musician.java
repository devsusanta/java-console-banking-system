package inheritance;

public class Musician implements Human{

  Keyboard myKeyboard = new Keyboard();

  public void playKeayboard() {
    System.out.println("Susanta is playing keyboard now.");
  }

  public void speak() {
    System.out.println("Musician will speak calm !");  //METHOD OVERRIDING
  }

  public void walk() {
    System.out.println("This is how musician will walk!");
  }


  public static void main(String[] args) {
    Musician a = new Musician();

    a.playKeayboard();
    a.walk();
    a.speak();
    a.myKeyboard.playSound();
  }
}
