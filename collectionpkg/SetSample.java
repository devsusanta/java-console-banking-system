package collectionpkg;

import java.util.TreeSet;

import mypackageb.Person;

public class SetSample {
  public static void main(String[] args) {
    /*
    HashSet<String> mySet = new HashSet<>();
    mySet.add("Apple");
    mySet.add("Orange");
    mySet.add("Mango");
    mySet.add("Guava");

    // for(String S : mySet) {
    //   System.out.println(S);
    // }

    HashSet<String> newSet = new HashSet<>(mySet);
    newSet.add("Watermelon");
    newSet.add("Litchi");
    newSet.add("Guava");

    for(String set: newSet) {
      System.out.println(set);
    }
       */
    
    TreeSet<Person> mySet = new TreeSet<>();
    mySet.add(new Person("Zia", 22, "Female"));
    mySet.add(new Person("Adam", 22, "Female"));
    mySet.add(new Person("Susanta", 28, "Male"));
    mySet.add(new Person("Rutu", 22, "Female"));

    for(Person p : mySet) {
      System.out.println(p.getName());
    }

  }
}
