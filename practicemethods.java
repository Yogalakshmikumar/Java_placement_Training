import java.util.Scanner;
public class practicemethods {
                                                               // student details //
    /*String name;
    int roll_no;
    int mark;
    void student(){
        System.out.println("Name of the Student: "+name);
        System.out.println("Roll.no: "+roll_no);
        System.out.println("Mark: "+mark);
    }
    public static void main(String[] args){
        practicemethods s1 = new practicemethods();
        s1.name = "Yogalakshmi";
        s1.roll_no=126;
        s1.mark=98;
        s1.student();
    }

                                                             // even or odd //
        static void evenorodd(int a){
            if(a%2==0){
                System.out.print("It is Even number: "+a);
            }
            else{
                System.out.print("It is odd number: "+a);
            }
        }
        public static void main(String[] args){
            int a= 67;
            evenorodd(a);
    }
 
                                                             // add,sub,mul //
        static int add(int a ,int b){
            return a+b;
        }
        static float sub(float a,float b){
            return a-b;
        }
        static int mul(int a , int b, int c){
            return a*b*c;
        }
        static float div(float a, float b){
            return a/b;
        }
        public static void main(String[] args){
            System.out.println("Addition:  "+add(567,987));
            System.out.println("Subtraction: "+sub(56.43f,34.56f));
            System.out.println("Multiplication: "+mul(67,90,56));
            System.out.println("Division: "+div(67.8f,54.5f));
        }
                                                   // calculate area of circle, rectangle, square // 



        static double calculateArea( double r){
            return 3.14*r*r; // circle //
        }
        static float calculateArea(int l,int b){
            return l*b;  
        }
        static int  calculateArea(int a){
            return a*a;
        }
        public static void main(String[] args){
              System.out.println("Area of the circle: "+calculateArea(4.5));
              System.out.println("Area of the rectangle: "+calculateArea(67,89));
              System.out.println("Area of the square: "+calculateArea(78));
        }
        
                                                  // employee details //

        String employeename;
        int salary;
        void employee(){
            System.out.println("Employee name: "+employeename);
            System.out.println("salary of the employee: "+salary);
        }
        public static void main(String[] args){
            practicemethods e1 = new practicemethods();
            e1.employeename = "Priya";
            e1.salary = 35000;
            e1.employee();
            e1.employeename="Yoga";
            e1.salary=40000;
            e1.employee();
            e1.employeename="Divya";
            e1.salary=50000;
            e1.employee();
        }/* */

                                                                // bank account //
        String accountholder;
        int account_no;
        String branch;
        int balance; 
        void bankaccount(){
            System.out.println("Account holder name: "+accountholder);
            System.out.println("Account no: "+account_no);
            System.out.println("Branch of the bank: "+branch);
            System.out.println("Balance: "+balance);
        } 
        public static void main(String[] args){
            Scanner sc= new Scanner(System.in);
            practicemethods a1 = new practicemethods();
            System.out.print("Enter the no.of.person: ");
            int a = sc.nextInt();
            sc.nextLine();
            for(int i=0;i<a;i++){
                System.out.print("Enter the account holder name: ");
                a1.accountholder = sc.nextLine();
                System.out.print("\nEnter the account.no: ");
                a1.account_no = sc.nextInt();
                 sc.nextLine();
                System.out.print("\nEnter the branch name: ");
                a1.branch = sc.nextLine();
                System.out.print("\nEnter your balance: ");
                a1.balance=sc.nextInt();
                sc.nextLine();
                a1.bankaccount();
            }


        }
       



}
