import java.util.Scanner;
public class recursion {
     Scanner sc = new Scanner(System.in);
    /*static void display(int n){
        if(n==0){
            return;
        }
        System.out.print(n+" ");
        display(n-1);
    }
    public static void main(String[] args){
        display(7);
    }
    static long display(int a){
        if(a==0 || a==1){
            return 1;
        }
        return a*display(a-1);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a= sc.nextInt();
        System.out.print("Factorial of " +a+":" +display(a));
    }
    static int fib(int b){
        if(b==0||b==1){
            return b;
        }
        return fib(b-1)+fib(b-2);
       

    }
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        int b= sc.nextInt();
        int sum =0;
        System.out.print("Fibonacci series: ");
        for (int i = 0; i < b; i++) {
            System.out.print(fib(i) + " ");
            sum+=fib(i);
        }
        System.out.print("Sum of the fibonacci series: "+sum);

    }/* */
                                                 // sum of digits //

    static int sumofdigits(int n){
        if (n==0){
            return n;
        }
        return n%10+ sumofdigits(n/10);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        System.out.print("Sum of digits: "+sumofdigits(n));

    }
}
