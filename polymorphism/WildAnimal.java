package polymorphism;

public class WildAnimal extends Animal {

	@Override
	public void eat() {
		// TODO Auto-generated method stub
		
    System.out.println("I will eat Meat");
	}

	@Override
	public void run() {
		// TODO Auto-generated method stub
		
    System.out.println("I am running at " + getMinSpeed());
	}

}
