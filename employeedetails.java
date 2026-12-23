import java.util.Scanner;
class employee{
    String employeeName;
    int employeeID;
    int salary;
employee(String employeeName,int employeeID,int salary){
    this.employeeName = employeeName;
    this.employeeID = employeeID;
    this.salary = salary;
 }
}

class manager extends employee{
    int bonus;
    manager(String employeeName,int employeeID,int salary,int bonus){
        super(employeeName, employeeID, salary);
            this.bonus = bonus;

    }

    double calculateTotalSalary(){
        double total = super.salary+bonus;
        return total;
    }
}
public class employeedetails {
    public static void main(String[] args){
        Scanner sc =new Scanner (System.in);
        String name = sc.nextLine();
        int id = sc.nextInt();
        int salary = sc.nextInt();
        int bonus = sc.nextInt();
        manager m = new manager(name,id,salary,bonus);
        System.out.println("Employee Name: "+m.employeeName);
        System.out.println("Employee ID: "+m.employeeID);
        System.out.println("Employee Salary: "+m.salary);
        System.out.println("Employee Bouns: "+m.bonus);
        System.out.println("Total salary: "+m.calculateTotalSalary());

    }
}
