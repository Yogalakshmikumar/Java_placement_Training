import java.util.Scanner;
public class atm {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the choice: ");
        int choice = sc.nextInt();
        switch (choice){
            case 1:
                System.out.print("You have choosen check balance");
                break;
            case 2:
                System.out.print("You have choosen Withdraw");
                break;
            case 3:
                System.out.print("You have choosen Mini statement");
                break;
            case 4:
                System.out.print("You have choosen Deposit");
                break;
            default:
                System.out.print("Inavild input");

        }
        sc.close();
    }    
}
