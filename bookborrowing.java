import java.util.Scanner;
class BooksNotAvailableException extends Exception {
    BooksNotAvailableException(String message){
        super(message);
    }
}
public class bookborrowing {
    static void borrowbook(int books) throws BooksNotAvailableException {
        int total_books = 30;
        if(books>total_books){
            throw new BooksNotAvailableException("Your requied book is not available");
        }
        else if (books<=0){
            throw new IllegalArgumentException("At least select one book to borrow.");
        }
        else{
            int bal = total_books-books;
            System.out.println("Remaining books: "+bal);
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter the no.of.books you want to borrow:");
        int quantity  = sc.nextInt();
    try{
        borrowbook(quantity);
    }
    catch(BooksNotAvailableException e){
        System.out.println(e.getMessage());
    }
    catch(IllegalArgumentException e){
        System.out.println(e.getMessage());
    }
    finally{
        sc.close();
    }
}
}




