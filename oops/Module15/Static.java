package oops.Module15;

public class Static {
    public static void main(String[] args){
 
        Student s1 = new Student( "Mohit",22 , 10);
       
        Student s2 =  new Student("rohit" , 10,5 );
            //  Student.college = "IIT COLLEge"; // static variable me value dalna aur access karte hai
        System.out.println(s2.name);
         System.out.println(s2.age);
          System.out.println(s2.rollNumber);
           System.out.println(Student.college);
    }
}
// static  ko hm variables and methods me use kr skte hai bs
// static ko  hm class aur  parameter me use nhi kar skte 

class Student{
    String name;
    int age ;
    int rollNumber ;
    static String college ;

    Student(String name , int age , int rollNumber ){
        this.name = name;
        this.age = age ;
        this.rollNumber = rollNumber ;
        
    }
    static{
    college = "IIT COLLEGE1";
} 
}
 

