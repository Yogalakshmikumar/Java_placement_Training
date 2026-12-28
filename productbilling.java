import java.util.InputMismatchException;
import java.util.Scanner;
public class productbilling {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        try{
        System.out.println("Enter the product price: ");
        int productprice = sc.nextInt();
        System.out.println("Enter the Quantity of the product: ");
        int quantity = sc.nextInt();
        if(productprice<=0){
            throw new IllegalArgumentException("Product price must be greater than zero."); 
        }
        else if (quantity<0){
            throw new IllegalArgumentException("Quantity cannot be negative.");
        }
        else if (quantity == 0 ){
            System.out.println("Please select at least one product");
        }
        else{
            int total = productprice*quantity;
            System.out.println("Total amount: "+total);
        }
        }
        catch(InputMismatchException e){
            System.out.println("Invalid input.");
        }
        catch(IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        finally{
            sc.close();
        }
        
    }
    
}
