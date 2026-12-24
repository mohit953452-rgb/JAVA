package oops.Module22;

import java.util.Objects;

public class hshcode {
    public static void main(){

        Student7 s1 = new Student7();
        s1.age = 12 ;
        s1.name  = "mohit";

        Student7 s2 = new Student7();
        s2.age = 12 ;
        s2.name= "mohit";

       // Student6 s3 = null; //null pointer exception aa jayega

        // Integer i=20; // classcast exception
       // System.out.println(s1.equals(s2)); // compares references
        //System.out.println(s1 == s2); // compares references

       // System.out.println(s1.hashCode() == s2.hashCode());

        System.out.println(s1.getClass().getName());
        System.out.println(s1 instanceof Student7);
        System.out.println(s1 instanceof Object);

    }
    
}
//instanceof operator checks if an object is instance of its class or any of its subclass
class Student7{
    int age;
    String name;

    @Override
    public String toString(){
        return (age + " ," + name);
    }

    @Override  // modifying now equals chceks values not references due to ovverriding
    public boolean equals(Object obj){
          if(obj == null){
            return false;
          }

          if(obj.getClass() != this.getClass()){
            return false;
          }

         Student7 s = (Student7)obj;  
        return (this.name == s.name && this.age == s.age);
    }

      @Override
      public int hashCode() {
        //    int result = 17 ;
        //    result = result*31 + age;
        //    result = result*31 +  (name == null ? 0 : name.hashCode());
        //    return result ;

          return Objects.hash(name ,age);

      }



}
