import java.util.Scanner;
import java.util.*;
public class stringbuild {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s1 = "i am learning java programming";
        StringBuilder s2 = new StringBuilder(s1);
        s2.append(" today");
        System.out.println(s2);
        System.out.println(s2.insert(4," the"));
        System.out.println(s2.delete(4,8));
        System.out.println(s2.deleteCharAt(31));
        System.out.println(s2.replace(31,35,"today"));
        System.out.println(s2.reverse());
        System.out.println(s2.capacity());
        s2.setCharAt(35,'I'); 
        System.out.println(s2);
        System.out.println(s2.reverse());
      

    }
}
