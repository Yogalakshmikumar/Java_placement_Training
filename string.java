import java.util.*;
import java.util.Scanner;
public class string {
    public static void main(String[] args){
        String s1 = "java";
        String s2 = "java";
        String s3 = new String("Java");
        System.out.println(s1==s2);
        System.out.println(s1==s3);
        String name= "java";
        name.concat("Programming");
        System.out.println(name);
        String nam=name.concat(" Programming");
        System.out.println(nam);
        System.out.println(name.length()); // returns the no.of.char //
        System.out.println(name.charAt(0)); // to find the string using index //
        System.out.println(s1.equalsIgnoreCase(s3)); // to ignore the case //
        String n1 ="Java";
        String n2 = "Python";
        String n3 = "Welcome";
        String n4= n1+" "+n2;
        System.out.println(n4);
        String result = n3.concat(" to c programming");
        System.out.println(result);
        String n5 = "10";
        int n6 = 90;
        System.out.println(n5+n6);
                                                    // substring //
        String n7 = "Vellore";
        System.out.println(n7.substring(3)); // substring(BeginIndex) //
        System.out.println(n7.substring(0,5)); //substring(BeginIndex,endIndex) // 
        String n8 = " Today is tuesday !!!!"; 
                                                 // case conversion //
        System.out.println(n8.toUpperCase());
        System.out.println(n8.toLowerCase());
        System.out.println(n8.trim());  // removes the leadind and trailing spaces //
         
                                               // Searching methods //
        System.out.println(n8.contains("is"));
        System.out.println(n8.indexOf("y"));
        System.out.println(n8.lastIndexOf("y"));
        System.out.println(n8.startsWith(" Today"));
        System.out.println(n8.endsWith("day"));

        
        



    }
}
