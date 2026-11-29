package polymorphism;

public class Elephant extends WildAnimal {

	@Override
	public void eat() {
		// TODO Auto-generated method stub

    System.out.println("I will eat Grass !");
	}

  public static void main(String[] args) {
    Elephant e = new Elephant();

    e.setMinSpeed("45 km/hr");
    e.eat();
    e.run();
  }

}
