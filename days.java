import java.util.Scanner;
public class days {
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter the day.no: ");
    int day = sc.nextInt();
    switch (day){
        case 1:
            System.out.print("Monday");
            break;
        case 2:
            System.out.print("Tueday");
            break;
        case 3:
            System.out.print("Wednesday");
            break;
        case 4:
            System.out.print("Thursday");
            break;
        case 5:
            System.out.print("Friday");
            break;
        case 6:
            System.out.print("Saturday");
            break;
        case 7:
            System.out.print("Sunday");
            break;
        default:
            System.out.print("Invalid");
        
    }
    sc.close();
    }
    

}
