package inheritance;

public class Artists implements Human {

  public void walk() {
    System.out.println("This is how Artists walk!");
  }
  public void speak() {
    System.out.println("This is how Artists speak!");
  }

  public void preparePainting() {
    System.out.println("Susanta is preparing for painting.");
  }

  public static void main(String[] args) {
    Artists a = new Artists();
    
    a.preparePainting();
    a.walk();
    a.speak();
  }
  
}
