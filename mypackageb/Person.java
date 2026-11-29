package mypackageb;

public class Person extends PersonSuper implements Comparable<Person> {

  public String getName() {
    return name;
  }
  public void setName(String name) {
    this.name = name;
  }
  
  @Override
  public boolean equals(Object arg0) {
    //  Auto-generated method stub
    return arg0 instanceof Person && this.name.equals(((Person) arg0).name);
  }
  @Override
  public int hashCode() {
    //  Auto-generated method stub
    return this.name.hashCode();
  }
  public int getAge() {
    return age;
  }
  public void setAge(int age) {
    this.age = age;
  }

  public String getGender() {
    return gender;
  }

  public void setGender(String gender) {
    this.gender = gender;
  }
 
  private String name;
  private int age;
  private String gender;

  public Person(String name, int age, String gender) {
    this();
    // System.out.println("Person3 argument customer");
    this.name = name;
    this.age = age;
    this.gender = gender;
  }

  public Person() {
    // System.out.println("Person default customer");
  }
  
  public void sleep() {
    if(age < 10) {
        System.out.println(name + " wil sleep more than 12 hours a day");
    }
    else if(age >= 10 && age <= 50) {
        System.out.println(name + " Will sleep less than 10 hours a day");
    }
    else {
        System.out.println(name + " Will sleep average 10 hours in a day");
    }
  }
  @Override
  public int compareTo(Person arg0) {
    //  Auto-generated method stub
    return name.compareTo(arg0.name);
  }  
}
