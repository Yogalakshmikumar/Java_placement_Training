import java.util.Scanner;
public class gcdandlcm {
    public static void main(String[] args){
                                              // GCD and LCM //
        Scanner sc = new Scanner(System.in);
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        int a = Math.abs(num1);
        int b = Math.abs(num2);
        while(b!=0){
            int temp = b;
            b= a%b;
            a=temp;
        }
        int gcd= a;
        int lcm  = (gcd==0)? 0:Math.abs(num1/gcd)*num2;
        System.out.println("The GCD is: "+gcd);
        System.out.println("The LCM is: "+lcm);

                                          // Outer diamond pattern //

        int n = sc.nextInt();
        for(int i =1 ; i<n;i++){
            for(int j = 1;j<=n-i;j++){
                System.out.print(" ");
            }
            for(int k =1; k<=2*i-1; k++){
                if(k==1 || k==2*i-1){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
        for(int i=n;i>=1;i--){
            for(int j =1; j<=n-i;j++){
                System.out.print(" ");
            }
            for(int k=1;k<=2*i-1;k++){
                if(k==1 || k==2*i-1){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
    
}
