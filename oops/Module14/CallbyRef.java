package oops.Module14;
//there is no call by refreence in java
//ye non primitive se kiye hai isliye call by value jaisa kaam kar rha
public class CallbyRef {
    public static void main(String[] args){
        Random r1 = new Random(4,5);

         System.out.println( r1.x + " ," + r1.y);
         addTen(r1);
        System.out.println( r1.x + " ," + r1.y);
    }
    static void addTen(Random r){
        r.x = r.x + 10 ;
        r.y =  r.y + 10 ;
    }
}

class Random{
    int x;
    int y ;

    Random(int x, int y){
        this.x = x;
        this.y = y ;
    }
}