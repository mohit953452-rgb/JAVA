package oops.Module13;

public class constructor {
    public static void main(String[] args){
        
        Student s1 = new Student();
        Student s2  = new Student("Aditya" );
        Student s3 =  new Student("Arya" , 20);
        Student s4 =  new Student("Arpit" , 25,103);
        Student s5 =  new Student("Abhi" , 15,20, "iit");

         System.out.println(s2.name + " " + s2.age);

          
    }
}

class Student {
    String name;
    int age;
    int rollNumber;
    String college;

    Student(){

    }

    Student(String name){
         this(name,0 , 0 ,null);
    }

    Student(String name , int age){
        this.name= name;
        this.age = age ;
    }

    Student(String name , int age , int rollNumber ){
            this.name = name ;
            this.age = age;
            this.rollNumber = rollNumber;
    }

     Student(String name , int age , int rollNumber , String college){
             this.name = name ;
            this.age = age;
            this.rollNumber = rollNumber;
            this.college = college;
    }

}