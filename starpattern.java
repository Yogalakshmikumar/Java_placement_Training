import java.util.Scanner;
public class starpattern {
    public static void main(String[] args){

                                                    // upper pyramid //

        for(int i= 1;i<=5;i++){
            for(int j = 1;j<=5-i;j++){
                    System.out.print("  ");
                }
            for(int k =1; k <= 2*i-1;k++){
                    System.out.print("* ");
            }

            System.out.println();
        }

                                                // lower pyramid //
        for(int i = 4; i>=1;i--){
            for(int j = 1;j<=5-i;j++){
                System.out.print("  ");
            }
            for(int k =1;k<=2*i-1;k++){
                System.out.print("* ");
            }
            System.out.println();
        }

                                                 // Square pattern //
        for(int i= 1; i<=4;i++){
            for(int j= 1; j<=4; j++){
                System.out.print("* ");
            }
            System.out.println();
        }

                                                 // Butterfly pattern //
         // upper butterfly // 
        int n=4;
        for(int i=1; i<=n; i++){
            // left star //
            for(int j =1; j<=i;j++){
                System.out.print("* ");
            }
            // middle space //
            for(int j = 1; j<=2*(n-i);j++){
                System.out.print("  ");
            }
             // right star //
            for(int j = 1; j<=i;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
        // lower butterfly //
        for(int i = n-1; i>=1;i--){
            for(int j =1;j<=i;j++){
                System.out.print("* ");
            }
            for(int j =1;j<=2*(n-i);j++){
                System.out.print("  ");
            }
            for(int j=1;j<=i;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
                                                           // Prime number //

       Scanner sc = new Scanner(System.in);
       System.out.print("Enter the num: ");
       int a = sc.nextInt();
       boolean isprime = true;
       if(a<=1){
        isprime = false;
       } 
       else {
        for(int i=2;i<a;i++){
            if(a%i==0){
                isprime = false;
                break;
            }
        }
       }
       if (isprime){
        System.out.print(a+" is a prime number\n");
       }
       else {
        System.out.print(a+" is not a prime number\n");
       }

                                                   // Armstrong number // 
        int num= sc.nextInt();
        int temp = num;
        int original = num;
        int count = 0;
        int digit;
        int sum =0;
        while(num!=0){
            count++;
            num /=10;
            
        }
        while(temp!=0){
            digit = temp%10;
            sum+=(int)Math.pow(digit,count);
            temp = temp /10;
        }
        if(original!=sum || original<0){
            System.out.print("It is not an Armstrong number");
        }
        else{
            System.out.print("It is a armstrong number");
        }
    }
}
