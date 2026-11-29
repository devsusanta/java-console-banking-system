package collectionpkg;

// import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.Vector;

// import mypackageb.Person;

public class ListSample {
  public static void main(String[] args) {

    /*
    ArrayList<String> myList = new ArrayList<>();
    myList.add("Apple");
    myList.add("Orange");
    myList.add("Mango");
    myList.add("Guava");

    // myList.remove("Orange");

    // System.out.println(myList.contains("Orange"));

    Collections.sort(myList);

    System.out.println(myList.size());

    for(String fruit : myList) {
      System.out.println(fruit);
    }
      */

    /*

    ArrayList<Person> myList = new ArrayList<>();

    myList.add(new Person("Zia", 22, "Female"));
    myList.add(new Person("Alex", 54, "Male"));
    myList.add(new Person("Morgan", 11, "Male"));

    Collections.sort(myList);

    for(Person name: myList) {
      System.out.println(name.getName());
    }
      */  

    // LINKED LIST

    LinkedList<String> myList = new LinkedList<>();
    
    myList.add("Susanta");
    myList.add("Ankhi");
    myList.add("Prapti");
    myList.add("Jhumu");

    Collections.sort(myList);

    for(String linkedList: myList) {
      System.out.println(linkedList);
    }

    Vector<String> myVector = new Vector<>();
    myVector.add("Hu");
    myVector.add("Ha");
    myVector.add("La");
    Collections.sort(myVector);
    for(String v : myVector) {
      System.out.println(v);
    }
  }
}
