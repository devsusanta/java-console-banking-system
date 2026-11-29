package array;

import mypackageb.Person;

public class myArray {
  public static void main(String[] args) {
    // int[] array = new int[4];
    // array[0] = 5;
    // array[1] = 8;
    // array[2] = 9;
    // array[3] = 6;

    // int[] array = {8,5,6,2,1};
    // for (int element : array) {
    //   System.out.print(element + " ");
    // }

    Person[] users = new Person[3];

        Person alex = new Person();
        alex.setName("Alex");
        alex.setAge(55);
        alex.setGender("Male");
        
        Person mia = new Person();
        mia.setName("Mia");
        mia.setAge(22);
        mia.setGender("Female");
        
        Person james = new Person();
        james.setName("James");
        james.setAge(65);
        james.setGender("Male");

        users[0] = alex;
        users[1] = mia;
        users[2] = james;

        System.out.println(users[0].getName());
        
   
  }
}
