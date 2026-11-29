package Random;

import java.util.ArrayList;
import java.util.List;

  class Student {
  String name;
  int marks;

  public Student(String name, int marks) {
    this.name = name;
    this.marks = marks;
  }

  @Override
  public String toString() {
    return "Student [name=" + name + ", marks=" + marks + "]";
  }
}

  public class StudentAnalyzer{

  public static void main(String[] args) {
    List<Student> students = new ArrayList<>();
    students.add(new Student("Amit", 75));
    students.add(new Student("Priya",94));
    students.add(new Student("santa", 8));
  
     List<Student> stu = new ArrayList<>();
     Student topper = students.get(0);

  for(Student s: students) {
    if(s.marks >= 50) {     
      stu.add(s);
    }
     if(s.marks > topper.marks) {
      topper = s;
    }
       
  }
  System.out.println("Topper: " + topper);
  System.out.println("Passed student: " + stu);
  }
}

  
  

