package Random;

class Student {
    String name;
    String grade;
    
    void displayInfo() {
      System.out.println(name + " get " + grade + " grade.");
    }
}
public class StudentGrade {
  public static void main(String[] args) {
    Student student = new Student();
    student.name = "Susanta";
    student.grade = "AA";
    student.displayInfo();
  }

  
}
