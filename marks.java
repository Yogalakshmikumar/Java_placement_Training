import java.util.Scanner;
public class marks {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your mark: ");
        int mark = sc.nextInt();
        if (mark <0 || mark >100){
            System.out.print("Invalid mark");
        }
        else if (mark >=90){
            System.out.print("Grade A");
        }
        else if (mark >=80){
            System.out.print("Grade B");
        }
        else if (mark >=70){
            System.out.print("Grade C");
        }
        else{
            System.out.print("Fail");
        }
        sc.close();
    }    
}
