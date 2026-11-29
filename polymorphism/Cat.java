package polymorphism;

public class Cat extends DomesticAnimal {

	@Override
	public void eat() {
		// TODO Auto-generated method stub
		super.eat();

    System.out.println("I will meat as well!");
	}

  public String run(boolean hasDanger) {
		// TODO Auto-generated method stub

    if(hasDanger) {
      System.out.println("I am running at 60 km/hr");
    }
    else {
      super.run();
    }
    return "Running";
		
	}

  public static void main(String[] args) {
    Cat c = new Cat();

    c.setMinSpeed("24 km/hr");
    c.eat();
    c.run(false);
  }

}
