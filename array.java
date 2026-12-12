import java.util.*;
import java.util.Scanner;
public class array {
    public static void main(String[] args){
                                           // Defalut values for the different data types in arrays //
        int[] n = new int [5];
        byte[] n1 = new byte [5];
        short[] n2 = new short [5];
        float[] n3 = new float [5];
        double[] n4 = new double [5];
        long[] n5 = new long [5];
        String[] n6 = new String [3];
        char[] n7 = new char[2];
        boolean[]n8 = new boolean[2];
        System.out.println(n[0]);
        System.out.println(n1[1]);
        System.out.println(n2[2]);
        System.out.println(n3[3]);
        System.out.println(n4[4]);
        System.out.println(n5[0]);
        System.out.println(n6[1]);
        System.out.println(n7[1]);
        System.out.println(n8[0]);

                                                     // display 2nd student marks //

        String [] students = new String [4];
        students[0] = "Priya";
        students[1]="Divya";
        students[2] = "John";
        students[3]="Tae";
        System.out.println(students[1]);
        System.out.println(Arrays.toString(students));
        int i=0;
        while(students.length>i){
            System.out.println(students[i]);
            i++;
        }

                                          // For each --> for access the all elements in the array //

        for(String a: students){
            System.out.print(a +" ");

        }

                                                       // get input from the user for the array //
        Scanner sc = new Scanner(System.in);
        System.out.println("\nEnter the no.of.people: ");
        int b  = sc.nextInt();
        int [] ages = new int[b];
        System.out.println("Enter "+b+" people ages");
        for(int j=0;j<b;j++){
            ages[j] = sc.nextInt(); 
        }
        System.out.println(b+" People ages");
        for(int j =0 ;j<b;j++){
            System.out.println(ages[j]);
        }

    }
}
