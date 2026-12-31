/*import java.util.function.BiFunction;
public class lambda {
    public static void main(String[] args){
        BiFunction <Integer, Integer, Integer> add = (a,b) -> a+b;
        int result = add.apply(10,20);
        System.out.println("Sum: "+result);
    }
    
}/* */

                                                        // MULTIPLE STATEMENTS WITH RETURN VALUE ///
/*import java.util.function.Function;
public class lambda {
    public static void main(String[] args){
        Function <Integer,Integer> calculate = number ->  {
            int square = number*number;
            return square;
        };
        int result = calculate.apply(67);
        System.out.println(result);
    }
}/* */

                                                          // USING COLLECTIONS IN LAMBDA //  
/*import java.util.ArrayList;
public class lambda {
    public static void main(String[] args){
        ArrayList<String> names = new ArrayList<>();
        names.add("ADC");
        names.add("IOP");
        names.add("DIY");
        names.forEach(name -> System.out.println(name));
    }
}/* */

                                                     // MULTIPLICATION IN LAMBDA//

/*import java.util.function.BiFunction;
public class lambda {
    public static void main(String[] args){
        BiFunction <Integer, Integer , Integer> mul = (a,b) -> a*b;
        int result = mul.apply(68,90);
        System.out.println("Result: "+result);
    }
}/* */

                                                    // EVEN OR ODD IN LAMBDA //   

/*import java.util.function.Function;
import java.util.*;
public class lambda{
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);
        Function <Integer , String> num = (a) -> (a%2==0) ? "Even":"Odd";
        int a = sc.nextInt();
        String result = num.apply(a);
        System.out.println(result);
    }
}/* */

                                                  // STUDENTS DETAILS //

/*import java.util.function.Function;
import java.util.*;
public class lambda{
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);
        ArrayList<String> stuName = new ArrayList<>();
        for(int i=0; i<5;i++){
            String name = sc.nextLine();
            stuName.add(name);
        }
        System.out.println("Students name list: ");
        stuName.forEach(name->
            System.out.println(name));
    }
}/* */

                                                      // CUBE OF THE NUMBER USING LAMBDA //  

import java.util.*;
interface num{
    int calculate(int a);
}
public class lambda{
    public static void main(String[] args){
        num<Integer> cube = a -> {
            int cub = a*a*a;
        } ;
        System.out.println(calculate(90));
    }
}

