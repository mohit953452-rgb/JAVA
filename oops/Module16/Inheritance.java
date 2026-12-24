package oops.Module16;

//Types of inheritance
  // simple inheritance
// multi-level inheritance 
 // hierarchial inheritance
 //multiple inheritance

public class Inheritance {
    public static void main(String[] args){

      EngineeringStudent  s = new EngineeringStudent();
       s.attendLab();
    }
}

class Student1{
    String name ;
    int age ;

    public void markAttendence(){
        System.out.println("Attendence marked");
    }
}

class EngineeringStudent extends Student1{
    void attendLab(){
        System.out.println("Lab attended");
    }
}