package oops.Module15;

public class Final {
    public static void main(){
        
        Random r1 = new Random();
        System.out.print(r1.PI);
    
        final int x ;
        x = 4 ; // java ek baar value daalne de deti hai ... theoratically nahi dena chhiye tha final mtlb ek baar hi value fix at initialization
        //x =5;
        System.out.println(x);
    }
}

class Random{
    final double PI  ;

    Random(){
        this.PI = 3.14 ;
    }

}

 // static final hm laga skte hai variable ke aage 
//  class Random{
//     static final doble PI;  // yha bhi value daal skte h hm pi ka

//     static{
//         PI = 3.14 ;
//     }
//  }