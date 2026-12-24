package oops.Module14;

public class Callbyval {
    public static void main(String[] args){
         int x = 5 ;
         int y = 6 ;

         System.out.println( x + " ," + y);

         addTen(x, y);
         System.out.print( x + " ," + y);
    }

    static void addTen(int x, int y){
        x = x+10;
        y = y+10 ;
    }
}

 