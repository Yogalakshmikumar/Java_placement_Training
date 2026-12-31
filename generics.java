import java.util.*;
/*public class generics {
    public static void main(String[] args){
        ArrayList marks = new ArrayList();
        marks.add(90);
        marks.add("Zero");
        marks.add(80);
        System.out.println(marks);
    }
} /* */


                                                                      /// GENERICS CLASSES // 
            
/*class Box <T> {
    T value;
    Box(T value){
        this.value = value;
    }
    void display(){
        System.out.println("Value: "+value);
    }

}
public class generics{
    public static void main(String[] args){
        Box <Integer> obj1 = new Box<>(100);
        Box <String> obj2 = new Box<>("Java");
        Box <Double> obj3 = new Box<>(100.90);
        obj1.display();
        obj2.display();
        obj3.display();



    }
}/* */ 


                                                                  // GENERICS METHOD //

/*public class generics{
    public static <T> void display(T value){
        System.out.println("Value: "+value);
    }
    public static void main(String[] args){
        display(100);
        display("Java");
        display(908.87);
    }
}/* */

                                                         // TWO PARAMETER IN GENERIC METHOD //
public class generics {
    public static <T , U> void display(T name , U marks){
        System.out.println("Name: "+name+" - "+"Mark: "+marks);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter the no.of.students: ");
        int n = sc.nextInt();
        for( int i = 0; i<n; i++){
            String name = sc.nextLine();
            int mark = sc.nextInt();

            display(name,mark);
        }
        display("Ryan",90);
        display("Bob",95);
        display("Leo",92);
    }
}
