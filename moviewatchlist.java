import java.util.*;
public class moviewatchlist {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        List <String> movie = new ArrayList<>();
        movie.add("Vikram");
        movie.add("Jailer");
        movie.add("Leo");
        movie.add("Master");
        try{
            System.out.println("Enter the position where you want to add the movie: ");
            int a = sc.nextInt();
            movie.add(a,"Kanchana");
        }
        catch(IndexOutOfBoundsException e){
            System.out.println("Error: IndexOutOfIndexBound");
        }
            System.out.println(movie);
            movie.remove("Leo");
            System.out.println(movie.contains("Jailer"));
        try{
            System.out.println("Enter the index of the movie you want to view: ");
            int b = sc.nextInt();
            System.out.println(movie.get(b));
        }
        catch(IndexOutOfBoundsException e){
            System.out.println("Error: IndexOutOfIndexBound");
        }
           System.out.println(movie); 
           Collections.sort(movie);
            System.out.println("Sorting the movie: "+ movie);
            System.out.println("No.of.movies: "+movie.size());   

        sc.close();
    }

}
