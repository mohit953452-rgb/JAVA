package oops.Module21;

public class immutable1 {
    public static void main(String[] args){
     
        
        College1 college = new College1("lpu", "haryanan");
     Student3 s1 =  new Student3(17,"aditya" , college);
   
     System.out.println(s1.getCollege().name); // lpu
     s1.getCollege().name = "iit bombay";
      System.out.println(s1.getCollege().name); // iit bombay
    
    }
}


//immutable
//defensive copy of college(non primitive)
final class Student3{
    private final int age;
    private final String name ;
    private final College1 college;

   Student3(int age, String name, College1 college){
    this.age = age;
    this.name = name;
    this.college = new College1(college.name, college.adress);
   }

   //getters

   public int getAge(){
    return this.age;
   }


   public String getName(){
    return this.name; 
   }

   public College1 getCollege(){
    return new College1(this.college.name , this.college.adress);
   }
}

//mutable

class College1{
    String name;
    String adress;

    College1(String name , String adress){
        this.name = name;
        this.adress = adress;
    }

}