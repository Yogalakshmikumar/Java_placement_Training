import java.util.*;
public class javacollection {
    public static void main(String[] args){
                                                     /////// ARRAY LIST //////
        /*ArrayList<Integer> marks = new ArrayList<>();
        marks.add(60);
        marks.add(70);
        marks.add(80);
        marks.add(90);
        System.out.println("Students marks : "+marks);
        System.out.println("Size of the array list: "+marks.size());/* */


                                                        // Display city //

       /* ArrayList<String> city = new ArrayList<>();
        city.add("Tirupur");
        city.add("Vellore");
        city.add("Arani");
        city.add("Arcot");
        city.add("Coimbatore");
        System.out.println("Cities: "+city);
        System.out.println("No.of.Cities: "+city.size());/* */


                                                            // shopping list //

        /*List<String> items = new ArrayList<>();
        items.add("Milk");
        items.add("Bread");
        items.add("Rice");
        items.add("Sugar");
        items.add("Chill powder");
        items.add("Biscuits");
        System.out.println("All items: "+items);
        System.out.println("Updating the 2nd element: "+items.set(1,"wheat Flour"));
        System.out.println("Checking the 5th element: "+items.contains("Chill powder"));
        System.out.println("Deleting the 4th element: "+items.remove(3));
        System.out.println("After all operations the list contains: "+items);/* */

                                                                // employee details //

        /*ArrayList<Integer> salary = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter five employee salary: ");
        for(int i =0;i<5;i++){
            int s = sc.nextInt();
            salary.add(s);
        }
        System.out.println("All employee salary: "+salary);
        System.out.println("No.of.employees salary: "+salary.size());
        System.out.println("Checking whether the 25000 amount salary exists or not: "+salary.contains(25000));
        salary.set(2,60000);
        System.out.println("After all operations the salary is :"+salary);/* */


                                                     // Assessment question //

        /*Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        String [] num = input.split(" ");
        ArrayList<Integer> vaild_num = new ArrayList<>();
        boolean hasInvalidNum = false;
        for(String nums :num){
            try{
                vaild_num.add(Integer.parseInt(nums));
            }
            catch(NumberFormatException e){
                System.out.println("Error");
                hasInvalidNum = true;
            }
        } 
        if(vaild_num.isEmpty()){
            System.out.println("No number is found to calculate");
        }
        else{
            int sum = 0;
            for(int vaildnum: vaild_num){
                sum+=vaildnum;
            }
            double avg = sum/vaild_num.size();
            System.out.println("Average: "+avg);
        }/* */

                                                            /////// ARRAY LIST /////
                                

                                                            ///// LINKED LIST /////   
                                                            

        /*Scanner sc = new Scanner (System.in);
        LinkedList<String> movie = new LinkedList<>();
        for(int i=0;i<5;i++){
            String input  = sc.nextLine();
            movie.add(input);
        }
        System.out.println("All movies borrow for the user: "+movie);
        movie.addFirst("Jailer 2");
        System.out.println("Adding the new movie at the beginning: "+movie);
        movie.addLast("Run");
        System.out.println("Adding the new movie at the end :"+movie);
        System.out.println("Displaying the first movie: "+movie.peek());
        System.out.println("Removing the first element: "+movie.poll());
        movie.remove("Kanchana 3");
        System.out.println("Removing the particular movie: "+movie);
        System.out.println("Checking the particular movie: "+movie.contains("Aranmanai 2"));
        System.out.println("No.of.movies: "+movie.size());
        System.out.println("Final linked list will be: "+movie);/* */

                                                        /////// LINKED LIST //////         
    
                                                    

        Scanner sc = new Scanner(System.in);
        Stack<Integer> num = new Stack<>();
        for(int  i=0 ; i<5; i++){
            int n = sc.nextInt();
            num.push(n);

        }
        System.out.println("Searching an element: "+num.search(5));
        System.out.println("Position of the popping element: "+(num.size()-1));
        int a = num.pop();
        System.out.println("After popping the element: "+num);

                

    }
} 
