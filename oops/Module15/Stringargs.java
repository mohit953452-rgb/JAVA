package oops.Module15;
//use of string arguments
public class Stringargs {
    public static void main(String[] args){
        //ye kahta hai ki jab hm print kra rhe hai to arguments bhi le skte hai;
        System.out.println("number of arguments are " + args.length);

        for(int i= 0 ; i< args.length ; i++){
            System.out.println("Argument" + i + " = " + args[i]);
        }
    }
}
