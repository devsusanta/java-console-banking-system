package mypackagea;

import mypackageb.*;

public class ClassObj {
    public static void main(String[] args) {
        Person alex = new Person("Susanta", 55, "Male");
        // alex.name = "Alex";
        // alex.age = 55;
        // alex.gender = "Male";
        alex.sleep();
        
        Person mia = new Person();
        mia.setName("Mia");
        mia.setAge(22);
        mia.setGender("Female");
        System.out.println(mia.getName());
        mia.sleep();
        
        Person james = new Person();
        james.setName("James");
        james.setAge(65);
        james.setGender("Male");
        System.out.println(james.getName());
        james.sleep();
        
    }
}

