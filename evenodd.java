import java.util.Scanner;
    public class evenodd{
        public static void main(String[] args){
            Scanner sc = new Scanner (System.in);
            System.out.print("Enter the num: ");
            int num = sc.nextInt();
            if (num%2==0){
                System.out.print("The number is Even number: "+num);
            }
            else{
                System.out.print("The number is Odd number: "+num);
            }
            sc.close();
        }
    }

