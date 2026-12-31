import java.util.*;
public class javacollection1 {
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);

                                                        /// ITERATOR //

       /* ArrayList <String> item = new ArrayList<>();
        item.add("Apple");
        item.add("Mango");
        item.add("Grapes");
        item.add("Carrot");
        System.out.println(item);
        Iterator <String> itr = item.iterator();
        while(itr.hasNext()){
            String name = itr.next();
            if(name.equals("Carrot")){
             itr.remove();

        }
        }
        System.out.println(item);/* */


                                                       /// LIST ITERATOR ///
    
    /*ArrayList<String> sub = new ArrayList<>();
    sub.add("Tamil");
    sub.add("English");
    sub.add("Maths");
    sub.add("Science");
    sub.add("Biology");
    ListIterator <String> subname = sub.listIterator();
    System.out.println("Forward: ");
    while(subname.hasNext()){
        String name = subname.next();
        System.out.println(name);
    }
    System.out.println();
    System.out.println("Backward: ");
    while(subname.hasPrevious()){
        String nam = subname.previous();
         System.out.println(nam);
    }/* */


                                                     //// COLLECTION SORT(), ASC AND DESC ////
         
        /*ArrayList<Integer> marks = new ArrayList<>();
        for(int i = 0 ; i<5; i++){
            int n = sc.nextInt();
            marks.add(n);
        } 
        Collections.sort(marks);
        System.out.println(marks);
        Collections.sort(marks,Collections.reverseOrder()); 
        System.out.println(marks);/* */
    
                                                     /// HASHSET IN COLLECTION SET ///                
    /*HashSet<String> course = new HashSet<>();
    course.add("Maths");
    course.add("C programming");
    course.add("C++ programming");
    course.add("Java programming");
    course.add(null);
    course.add(null);
    System.out.println(course);
    System.out.println(course.contains("Java programming"));
    course.remove("C++ programming");
    System.out.println(course) ; 
    System.out.println(course.size());/* */                                     
    

                                            // LINKEDLIST HASHSET IN COLLECTION SET //    
                                            
    /*LinkedHashSet <String> movie = new LinkedHashSet<>();
    movie.add("Leo");
    movie.add("Master");
    movie.add("Vikram");
    movie.add("Kanchana 3");
    movie.add("Run");
    System.out.println(movie);
    movie.remove("Leo");
    System.out.println(movie.contains("Master"));
    System.out.println(movie);
    System.out.println(movie.size());/* */

                                                       // MAP INTERFACE //     

    Map<Integer , String> students = new HashMap<>();
    students.put(101,"abc");
    students.put(102,"bbc");
    students.put(103,"ccc");
    System.out.println("Display");
    for(Map.Entry<Integer, String> entry: students.entrySet()){
        
    }



    
    }
}

                                    
