import java.util.Scanner;
class person {
    String name;
    int age;
    person(String name, int age){
        this.name = name;
        this.age = age;

    }
    void displaydetails(){
        System.out.println("Student name: "+name);
        System.out.println("Age: "+age);
    }
}
class student extends person{
    int roll_no;
    int mark1, mark2,mark3;
    student(String name, int age, int roll_no,int mark1, int mark2 , int mark3){
        super(name,age);
        this.roll_no = roll_no;
        this.mark1 = mark1;
        this.mark2 = mark2;
        this.mark3 = mark3;
    }
    void calculateTotalMarks(int mark1,int mark2, int mark3){
        int Total = mark1+mark2+mark3;
        System.out.println("Total marks: "+Total);
        calculateAverage(Total);

    }
    void calculateAverage(double Total){
        double avg = Total/3.0;
        System.out.printf("Average: %.2f",avg);
        if(avg>=90){
            System.out.println("\nGrade: A");
        }
        else if (avg >= 75 && avg <= 89){
            System.out.println("\nGrade: B");
        }
        else if (avg >= 50 && avg <=74){
            System.out.println("\nGrade: C");
        }
        else {
            System.out.println("\nFail");
        }
    }
    @Override
    void displaydetails(){
        System.out.println("Roll Number: "+roll_no);
    }

}
public class studentdetails{
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);
        String name= sc.nextLine();
        int age = sc.nextInt();
        int roll_no = sc.nextInt();
        int mark1 = sc.nextInt();
        int mark2 = sc.nextInt();
        int mark3 = sc.nextInt();
        person p = new person(name,age);
        student s= new student(name,age,roll_no,mark1,mark2,mark3);
        p.displaydetails();
        s.displaydetails();
        s.calculateTotalMarks(mark1,mark2,mark3);
    }
}
