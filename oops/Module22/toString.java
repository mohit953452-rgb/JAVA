package oops.Module22;

public class toString {
    public static void main(String[] args){
        Student5 s1 = new Student5();
         s1.age = 12 ;
         s1.name = " mohit";
         System.out.println();
         System.out.println(s1.toString());
         System.out.println(s1); // println function andar se khud se tostring implement kr leti hai
         
       
         //System.out.println(s1.age + " , " + s1.name);
    }
}

class Student5{
    int age;
    String name;

    @Override 
    public String toString(){
        return (age + " , " + name);
    }
   
}
