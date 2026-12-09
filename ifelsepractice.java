import java.util.Scanner;
public class ifelsepractice {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the num: ");
        int num = sc.nextInt();
        if (num > 0){
            System.out.print("The given number is positive " +num);
        }
        else {
            System.out.print("The given number is negative "+num);
        }
        sc.close();
    }
}

