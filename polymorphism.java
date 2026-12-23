import java.util.Scanner;                                                         
                                                    // method overloading //
/*class student{
    int add(int a,int b){
        return a+b;
    }
    int add(int a,int b, int c) {
        return a+b+c;

    }
    double add(double a, double b){
        return a*b;
    }
}public class polymorphism {
    public static void main(String [] args){
        student s1 = new student();
        System.out.println(s1. add(19,56));
        System.out.println(s1.add(56,89,45));
        System.out.println(s1.add(354.09,3126.90));  
    }

}/* */


                                                       // practice questions  //
          // method overloading // 

/*class student {
    double Total;
    double avg;
    void calculateTotal(int mark1, int mark2 , int mark3){
        Total = mark1+mark2+mark3;
        System.out.println("Total marks: "+Total);
        avg = Total/3;
        System.out.printf("Average: %.2f\n",avg);

    }
    void calculateTotal(double mark1 ,double mark2, double mark3){
        Total = mark1+mark2+mark3;
        System.out.println("Total marks: "+Total);
        avg = Total/3;
        System.out.printf("Average: %.2f",avg);
    }
}
public class polymorphism{
public static void main(String[] args){
    student s= new student();
    s.calculateTotal(89,90,79);
    s.calculateTotal(67,76,98);
 }
}/* */

                                                                // Method overriding //

/*class vehicle{
    void start(){
        System.out.println("Vehicle is starting");
    }
}
class car extends vehicle{
    @Override
    void start(){
        System.out.println("Car is starting");
    }
}
class bike extends vehicle{
    @Override
    void start(){
        System.out.println("Bike is starting");
    }
}
class bus extends vehicle{
    @Override
    void start(){
        System.out.println("Bus is Starting");
    }
}
public class polymorphism{
    public static void main(String[] args){
        vehicle v = new vehicle();
        v.start();
        car c = new car();
        c.start();
        bike b = new bike();
        b.start();
        bus bu = new bus();
        bu.start();

    }
}/* */

                                                 // Method overriding - using parameter //
                                                 
class employee{
    String name;
    int employeeID;
    int salary;
    void calculateBonus(int salary){
    }
}
class manager extends employee{
    @Override
    void calculateBonus(int salary){
        double bonus = salary*0.15;
        System.out.println("Bonus of the manager: "+bonus);
        System.out.println("Salary of the manager with the bonus: "+(salary+bonus));
    }
}
public class polymorphism{
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);
        manager m = new manager();
        int salary = sc.nextInt();
        m.calculateBonus(salary);
    }
}