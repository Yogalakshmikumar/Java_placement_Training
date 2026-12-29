import java.util.*;
public class undooperation {
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);
        Vector <String> text = new Vector<>();
        Stack <String> action = new Stack<>();
        for(int i =0 ;i<5;i++){
            String n= sc.nextLine();
            text.add(n);
        }
        for(String texts : text){
        action.push(texts);
        }
        System.out.println(text);
        System.out.println(action.peek());
        System.out.println(action.pop());
        System.out.println(action.push("Type python"));
        System.out.println(action.search("Type detele"));
        if(action.isEmpty()){
            System.out.println("The stack is empty cannot perform the action");

        }
        System.out.println(action);
        System.out.println(text);

    }
    
}
