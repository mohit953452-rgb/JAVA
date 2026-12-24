package oops.Module16;

public class Super {
    public static void main(String[] args){
    //   EngineeringStudent1 es1 = new EngineeringStudent1();
    //   es1.print();

      EngineeringStudent1 es2 = new EngineeringStudent1("mohit",20,3 ,"IIT Guwhati");
      es2.print();
    }
}

class Student2{
    String name;
    int age;
    int rollNo;

    Student2(String name , int age, int rollNo){
        this.name = name ;
        this.age = age;
        this.rollNo = rollNo;
    }

    void print(){
        System.out.println(name + " ," + age +" ," + rollNo);
    }
}

class EngineeringStudent1 extends Student2{
    String college;

     EngineeringStudent1(String name  , int age , int rollNo,String college){
         super(name,age,rollNo); // call ke deta hai parent ke constructorko

         this.college = college;
     }
    void print(){
        super.print();
         System.out.println(college);
           
    }
}
