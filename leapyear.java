import java.util.Scanner;
public class leapyear {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the year: ");
        short year = sc.nextShort();
        if(year%400==0 ||(year%4==0 && year%100!=0)){
            System.out.print("It is leap year: "+year);
        }
        else{
            System.out.print("It is not a leap year: "+year);
        }
        sc.close();
    }
}
