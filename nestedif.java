import java.util.Scanner;
public class nestedif {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the num1: ");
        int num1 = sc.nextInt();
        System.out.print("Enter the num2: ");
        int num2 = sc.nextInt();
        System.out.print("Enter the num3: ");
        int num3 = sc.nextInt();
        if (num1 > num2 && num1 >num3){
            System.out.print("Num1 is greater: "+num1);    
        }
        else {
            if(num2 >num3){
                System.out.print("Num2 is greater: "+num2);
            }
            else {
                System.out.print("Num3 is greater: "+num3);
            }
        }
        sc.close();

    }
}
