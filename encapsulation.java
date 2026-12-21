class Student{
    private String name;
    private int marks;
    // getter method for name //
    public String getName(){
        return name;
    }   
     // getter method for marks //
     public int getmarks(){
        return marks;
     }
     
     // setter method for name //
     public void setName(String name){
        this.name = name;
     }
     
     // setter method for name //
     public void setMark(int marks){
        this.marks=marks;
     }

}
    public class encapsulation {
        //private variable - data hiding
    /*private double balance;
    // method to deposit
    public void deposit(double amount){
        if(amount>0){
            balance+=amount;
            System.out.println("Amount deposited: "+amount);
        }else{
            System.out.println("Invalid amount");
        }
    }


    //method to withdraw
    public void withdraw(double amount){
        if(amount>0 && amount<=balance){
            balance-=amount;
            System.out.println("Amount withdrawn: "+amount);
        }else{
            System.out.println("Insufficient balance or invalid amount");
        }
    }

    //method to disp[lay balance
    public void displayBalance(){
        System.out.println("Your balance: "+balance);
    }
    //main method
    public static void main(String[] args) {
        encapsulation b1=new encapsulation();
        b1.deposit(50000);
        b1.withdraw(34000);
        b1.displayBalance();   
    } 
     public static void main(String[] args){
        Student s1 =new Student();
        s1.displaymarks();
     }/* */

     // getter and setter for accessing the private the variable //
     
     public static void main(String[] args){
        Student s1 = new Student();
        s1.setName("Yoga");
        s1.setMark(99);
        System.out.println("Name of the student: "+s1.getName());
        System.out.println("Mark of the student: "+s1.getmarks());
     }
}
