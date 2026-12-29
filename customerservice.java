import java.util.*;
public class customerservice {
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);
        LinkedList <String> customer = new LinkedList<>();
        customer.add("Arun");
        customer.add("Banu");
        customer.add("Charan");
        customer.add("Divya");
        customer.addFirst("Balu");
        System.out.println(customer);
        customer.addLast("Ryan");
        System.out.println(customer);
        System.out.println(customer.peekFirst());
        System.out.println(customer.peekLast());
        System.out.println(customer.poll());
        if(!customer.isEmpty()){
            customer.removeLast();
        }
        else{
            System.out.println("The Queue is empty");
        }
        System.out.println(customer.contains("Divya"));
        System.out.println(customer);
        sc.close();
    }
    
}
