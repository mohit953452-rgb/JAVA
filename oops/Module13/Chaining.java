package oops.Module13;

public class Chaining {

    public static void main(String[] args){
        
        Student s1 = new Student();
        Student s2  = new Student("Aditya" );
        Student s3 =  new Student("Arya" , 20);
        Student s4 =  new Student("Arpit" , 25,103);
        Student s5 =  new Student("Abhi" , 15,20, "iit");

         System.out.println(s1.name );
         System.out.println(s1.age);
         System.out.println(s1.rollNumber);

          
    }
}

class Student {
    String name;
    int age;
    int rollNumber;
    String college;

    Student(){
     this("unknown");
     System.out.println("i am the first constructor");
    }

    Student(String name){
         this(name, 0);
         System.out.println("i am the second constructor");
    }

    Student(String name , int age){
        this(name,age,0);
        System.out.println("i am the third constructor");
    }

    Student(String name , int age , int rollNumber ){
           this(name,age, rollNumber, "unknown");
           System.out.println("i am the fourth constructor");
    }

     Student(String name , int age , int rollNumber , String college){
             this.name = name ;
            this.age = age;
            this.rollNumber = rollNumber;
            this.college = college;
    }


}
