import java.util.Scanner;
public class looping {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int i =0;
        while(i<5){
            System.out.println("Hello World");
            i++;
        }

                                         // print 1 to 20 even numbers using while loop //

        int a= 1;
        while (a<=20){
            if(a%2==0){
                System.out.print(a +" ");

            }
            a++;
        }

                                            // print sum of first 5 natural numbers using while //


        int b= 1;
        int sum = 0;
        do{
            sum+=b;
            b++;

        }
        while(b<=5);   
        System.out.println("Sum of first 5 natural numbers:" +sum);

                                                 // multiplication table of 7 //
        int c = 1;
        while (c<=10){
            System.out.println(c+" x 7 = "+c*7);
            c++;
        }

                                                    // do-while example program //
        int d = 1;
        do {
            System.out.println(d);
            d++;
        }
        while(d<=5);
        int option; 
        do{
            System.out.println("--Welcome--");
            System.out.println("1.Recharge");
            System.out.println("2.Balance check");
            System.out.println("3.data check");
            System.out.println("4.Back");
            option = sc.nextInt();
        } while (option!=0);
         System.out.println("Exit successfully");


                                                                 // FOR LOOP //

          for(int x = 0; x<3; x++){
            for(int y =0; y<3; y++){
                if(x==y) break;
                System.out.print(x+""+y+" ");
            }
          }

                                                             // Factorial //

          System.out.print("Enter the num:");
          int n = sc.nextInt();
          int fact = 1;
          for(int k =1;k<=n;k++){
            fact = fact*k;
          }
          System.out.println("Factorial of "+n +":" +fact);
        
                                                              // loop control // 

          for(int z =1; z<=30;z++){
            if(z%5==0){
                continue;
            }
            else {
                System.out.print(z+" ");
            }
          }

                                                      // Nested For Loop //

        

    }
}
