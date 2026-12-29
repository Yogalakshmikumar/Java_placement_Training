import java.io.*;
import java.util.Scanner;
/*public class exception {
    /*public static void main(String[] args){
        int[] arr = {10,56,90,34};
        try{
            int a=89;
            int b = 0;
            int result = a/b;
            System.out.println(result);
        }
        catch (ArithmeticException e){
            System.out.println("Not divide by 0");
        }
        try{             // for each error one seperate try and catch block 
            System.out.println(arr[7]);

        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Invalid index ,the index is between:0-"+(arr.length-1));
        }
        System.out.println("Program is completed");
    }/* */

                                            // Nested try and catch blocks //

    /*public static void main(String[] args){
        int total_amt = 5000;
        int quantity = 0;
        try{
            System.out.println("order process started");
            try{
                int pricePerItem = total_amt /quantity;
                System.out.println("Price: "+pricePerItem);
            }
            catch(ArithmeticException e){
                System.out.println("Error: Quantity cannot be Zero");
            }
            System.out.println("Order details checked");
            int[] arr = {10,20,30};
            System.out.println(arr[3]);
        }
        catch(Exception e){
            System.out.println("Error: order is invaild");
        }
        System.out.println("Process completed , thank you for the visit");
    }/* */

                                                      //practice programs//

    /*public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int salary = 0;
        int bonus = 0;
        try{
            System.out.println("Employee details"); 
            int empId= sc.nextInt();
            sc.nextLine(); 
            String empname = sc.next();
        try{
        System.out.println("Enter the salary: ");
        salary = sc.nextInt();
        System.out.println("Enter your bonus: ");
        bonus = sc.nextInt();
        }
        catch(Exception e){
            System.out.println("Error: invaild input ");
            return;
        }
         int final_salary = salary+bonus;
         System.out.println("\n--- Employee Details ---");
            System.out.println("Employee ID   : " + empId);
            System.out.println("Employee Name : " + empname);
            System.out.println("Basic Salary  : " + salary);
            System.out.println("Bonus         : " + bonus);
            System.out.println("Final Salary  : " + final_salary);
    }
    catch(Exception e){
        System.out.println("Error: The employee details are invaild so please enter the vaild employee details");
    }

    }/* */


                                                          // using throw voting age //

    /*public static void main(String[] args){ 
    Scanner sc = new Scanner (System.in);                                                     
    System.out.println("Enter your age");
    int age = sc.nextInt();
    try{
        if(age<18){
            throw new Exception("You are not eligiable to vote ");
        }
        System.out.println("You're eligiable to vote ");
    }
    catch(Exception e){
        System.out.println(e.getMessage());
    }

    }/* */


                                        // amount balance using throw,try, catch //
    /*public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your balance: ");
        int bal = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter the withdrawal amount: ");
        int with = sc.nextInt();
            if(with<=0){
                throw new IllegalArgumentException("Invaild withdrawal amount"); // we are wantedly using the throw so it will display like the error only//
            }
            if(with>bal){
                throw new IllegalArgumentException("Insufficient balance");
            }
            System.out.println("Your balance: "+(bal-with));

        }/* */

                                               // practice password lengthcheck program //

    /*public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your password: ");
        String password = sc.nextLine();
        if(password.length()<8){
            throw new IllegalArgumentException("Password must contain the 8 characters");
        }
        System.out.println("Password accepted");
    }/* */

                                      // practice program --> price and  quantity //

    /*public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the quantity of the item you have purchased");
        int quantity = sc.nextInt();
        int product = 1000;
        if(quantity<=0){
            throw new IllegalArgumentException("Invalid quantity must purchase something");
        }
        int total = product*quantity;
        System.out.println("Total price: "+total);
    }/* */

                                                                 // throws //

    /*static void checkage(int age) throws Exception{
        if(age<18){
            throw new Exception ("You're are not eligible");
        }
        System.out.println("You're eligible ");
    }
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter your age: ");
        int age = sc.nextInt();
        try{
            checkage(age);
        }
        catch(Exception e){
            System.out.println("Error");
            System.out.println(e.getMessage());
        }
    }/* */


                                              // practice program --> divide the 2 nums //

    /*static void divide(double num1,double num2) throws Exception{
        if(num2==0){
            throw new ArithmeticException("Number cannot be divide by Zero");
        }
        System.out.printf("Result: %.2f",(num1/num2));
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the num 1: ");
        double num1= sc.nextDouble();
         System.out.println("Enter the num 2: ");
        double num2= sc.nextDouble();
        try{
            divide(num1,num2);
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }

    }
}/* */


                                            // Practice program  ---> balance and withdraw //

/*class InSufficient extends Exception{
        InSufficient (String message){
            super(message);
    }
}

public class exception{
    static void checkbalance(int with,int bal) throws InSufficient{
        if(with<=0){
            throw new InSufficient("Invalid withdrawal");
        }
        if(with >bal){
            throw new InSufficient("Insufficient balance cannot withdraw the amount");
        }
        System.out.println("Balance: "+(bal-with));
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your balance ");
        int bal = sc.nextInt();
        System.out.println("Enter the amount you want to withdraw") ;
        int with  = sc.nextInt();
        try{
            checkbalance(with,bal);
        }
        catch(InSufficient e){
            System.out.println(e.getMessage());
        }

    }
}/* */

                                                   // prctice program --> students marks //

class InvaildMarksException extends Exception{
    InvaildMarksException(String message){
        super(message);
    }
}
public class exception{
    static void checkmarks(int mark) throws InvaildMarksException{
        if(mark<0 || mark>100){
            throw new InvaildMarksException("Invalid mark enter the vaild mark");
        }
        else if(mark>=35){
            System.out.println("Student Passed");
        }
        else{
        System.out.println("Student Fail");
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the student mark: ");
        int m= sc.nextInt();
        try{
            checkmarks(m);
        }
        catch(InvaildMarksException e){
            System.out.println(e.getMessage());
        }
    }
}

