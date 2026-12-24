        package oops.Module12;

        public class Student {
            public static void main(String[] args){

                B b = new B();
                b.name = "m";
                b.roll_no = 199 ;
                b.age = 1;
                b.college = "piet";

                b.markAttendence();
                b.print();
                
            }
        }

      class B{
        String name;
        int roll_no;
        int age;
        String college;

        void markAttendence(){
            System.out.println("Attendence is marked " + name);
        }

        void print(){
            System.out.println( name+ " ," + roll_no + " , " + age +" ," + college );
        }
    }
