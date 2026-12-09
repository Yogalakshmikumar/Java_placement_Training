import java.util.Scanner;
public class decisionmaking{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your height: ");
        double height = sc.nextDouble();
        sc.nextLine();
        System.out.print("Enter your age: ");
        int age = sc.nextInt();
        if (height >= 150.55){
            if (age >= 20){
                System.out.print("You are allowed to ride in the rollercoster");
            } 
            else {
                System.out.print("you are underage");
            }      
        }
        else {
            System.out.print("You are not allowed to ride in the rollercoster ");
        }
        sc.close();

    }
}