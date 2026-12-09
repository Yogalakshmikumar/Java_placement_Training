import java.util.Scanner;
public class userinput{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String Name = sc.nextLine();
        System.out.print("Enter your Department: ");
        String Dept = sc.nextLine();
        System.out.print("Enter your age: ");
        int Age = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter your favorite colour: ");
        String colour = sc.nextLine();
        System.out.print("Enter your Hobby: ");
        String hob = sc.nextLine();
        System.out.print("Enter your lucky number: ");
        int num = sc.nextInt();
        System.out.print("Enter your height: ");
        double ht = sc.nextDouble();
        System.out.print("isPassed: ");
        boolean pass = sc.nextBoolean();
        System.out.print("Enter your mark: ");
        byte mark = sc.nextByte();
        sc.close();
        

    }
}