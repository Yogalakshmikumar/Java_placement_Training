import java.util.Scanner;
public class vote {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the age: ");
        int age = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter your Citizenship: ");
        String citizen = sc.nextLine();
        if(age >= 18){
            if (citizen.equals("indian")){
                System.out.print("You are allowed to vote");
            }
            else {
                System.out.print("You are not allowed to vote");
            }
        }
        else {
                System.out.print("You are not allowed to vote");
        }
        sc.close();
    }
}
