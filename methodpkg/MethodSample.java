package methodpkg;

public class MethodSample {
  public static void main(String[] args) {
    MethodSample obj = new MethodSample();
    obj.sayHello("male");
    
  }

   private void sayHello(String gender) {
    String newText = gender.equalsIgnoreCase("Male") ? "Hello, Sir" : "Hello, Mam!";
    System.out.println(newText);
  }

}
