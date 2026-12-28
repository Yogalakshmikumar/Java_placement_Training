import java.util.Scanner;
class employee{
    protected String name;
    protected double basesalary;
    employee(String name , double basesalary){
        this.name = name;
        this.basesalary = basesalary;
    }
    double calculatesalary(){
        return basesalary;
    }
}
class manager extends employee{
    manager(String name, double basesalary){
        super(name,basesalary);
    }
    @Override
    double calculatesalary(){
            return basesalary*1.20;
         
    }
}
class intern extends employee{
    intern(String name , double basesalary){
        super(name,basesalary);
    }
    @Override
    double calculatesalary(){
         return basesalary*0.50;
       
    }
}
public class employeebasesalary {
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);
        if(!sc.hasNextInt()){
            sc.close();
            return;
        }
        int n = sc.nextInt();
        employee [] staff = new employee[n];
        for( int i =0 ; i<n;i++){
            char type= sc.next().toUpperCase().charAt(0);
            String name= sc.next();
            double basesalary = sc.nextDouble();
            if(type == 'M'){
                staff[i] = new manager(name,basesalary);
            }
            else if (type == 'I'){
                staff[i]  = new intern(name,basesalary);
            }
            else {
                staff[i] = new employee(name,basesalary);
            }
   
        }
        double totalpay = 0.0;
        for(employee emp : staff){
            double salary = emp.calculatesalary();
            totalpay+=salary;
            System.out.printf("%s %.2f%n",emp.name,salary);
        }
        System.out.printf("total %.2f%n", totalpay);
        sc.close();

    }
}
