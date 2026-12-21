public class constructor {
    /*String name;
    int age;
    constructor(){          // without constructor the default value will be created 
        name = "Priya";    // default constructor string= null, int = 0
        age = 20;         //
    }
    void display(){
        System.out.println("Name: "+name);
        System.out.println("Age: "+age);
    }
    public static void main(String[] args){
        constructor s1=new constructor();
        s1.display();
    }

                                                // parametrized constructor //
    String name;
    int age;
    constructor(String n, int a){
        name = n;
        age = a;
    }
    void display(){
        System.out.println("Name: "+name);
        System.out.println("Age: "+age);
    }
    public static void main(String[] args){
        constructor s1 = new constructor("ABC",30);
        s1.display();
    }

                                // constructor overloading //

    String name;
    int age;
    String Dept;
    constructor(){        // constructor 1: No parameter
        name = "Unknown";
        age = 0;
        Dept ="Not assign";
    }
    constructor(String n){  // constructor 2: with one parameter
        name =n;
        age = 20;
        Dept = "CS";

     }
     constructor(String n,int a){  // constructor 3: with two parameter
        name =n;
        age = a;
        Dept= "AI&DS";
     }
     constructor(String n,int a,String Department){  // constructor 4: with three parameter
        name= n;
        age = a;
        Dept = Department;
     }
     void display(){
        System.out.println("Name: "+name);
        System.out.println("Age: "+age);
        System.out.println("Department: "+Dept);
     }
     public static void main(String[] args){
        constructor s1 = new constructor();
        constructor s2 = new constructor("ABC");
        constructor s3= new constructor("Yoga",20);
        constructor s4 = new constructor("Tamil",45,"B.Sc");
        s1.display();
        s2.display();
        s3.display();
        s4.display();

                                                   // this keyword //
     }
    
     String name;
     int age;
     constructor(String name,int age){
        this.name=name;
        this.age=age;
     }
     void display(){
        System.out.println("Name: "+name);
        System.out.println("Age: "+age);
     }
     public static void main(String[] args){
        constructor s1 = new constructor("Yoga",20);
        s1.display();
     }
    String name = "Yoga";
    void display(){
        System.out.println("Name: "+name);
    }
    void show(constructor s){
        s.display();
    }
    void callDisplay(){
        // passing current display
        show(this);
    }
    public static void main(String[] args){
        constructor s1= new constructor ();
    }/* */


                                                            // using constructor bank account //
    String acc_holder;
    int balance;
    String branch;
    constructor(String n, int b, String branch){
        acc_holder = n;
        balance = b;
        this.branch=branch;

    }
    void bankaccount(){
        System.out.println("Account holder name: "+acc_holder);
        System.out.println("Balance: "+balance);
        System.out.println("Branch: "+branch);
    }
    public static void main(String[] args){
        constructor a1 = new constructor("Yoga",500000,"Tirupur");
        a1.bankaccount();
    }

    

}
