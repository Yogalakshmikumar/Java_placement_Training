import java.util.Scanner;
public class bill {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the units: ");
        int unit = sc.nextInt();
        if (unit <0 ){
            System.out.print("Invaild unit");
        }
        else if(unit <= 200 ){
            double bill = unit*2.5;
            System.out.print("Your bill amount: "+bill);
        }
        else if (unit <= 300){
            double bill = unit*3.5;
            System.out.print("Your bill amount: "+bill);
        }
         else if (unit <= 400){
            double bill = unit*5.5;
            System.out.print("Your bill amount: "+bill);
        }
        else {
            double bill = unit*10;
            System.out.print("Your bill amount: "+bill);
        }
        sc.close();

    }    
}
