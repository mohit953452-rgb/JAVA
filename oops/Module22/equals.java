package oops.Module22;

public class equals {
    public static void main(){

        Student6 s1 = new Student6();
        s1.age = 12 ;
        s1.name  = "mohit";

        Student6 s2 = new Student6();
        s2.age = 12 ;
        s2.name= "mohit";

       // Student6 s3 = null; //null pointer exception aa jayega

        // Integer i=20; // classcast exception
        System.out.println(s1.equals(s2)); // compares references
        //System.out.println(s1 == s2); // compares references

    }
}

class Student6{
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

         Student6 s = (Student6)obj;  
        return (this.name == s.name && this.age == s.age);
    }



}
