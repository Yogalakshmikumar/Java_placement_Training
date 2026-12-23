import java.util.Scanner;
abstract class payment{
    String name;
    int transid;
    int amt;
    abstract void display();
    payment(String name , int transid, int amt){
        this.name =name;
        this.transid = transid;
        this.amt = amt;
    }

}
class creditcard extends payment{
    int creditcardID;
    creditcard(String name, int transid, int amt,int creditcardID){
        super(name,transid,amt);
        this.creditcardID = creditcardID;
    }
    @Override
    void display(){
        System.out.println("Name of the payer: "+name);
        System.out.println("Transcation ID: "+transid);
        System.out.println("Amount to be pay :"+amt);
        System.out.println("Payment successful");
    }

}
class UPI extends payment{
    int UPIid;
    UPI(String name, int transid, int amt,int UPIid){
        super(name,transid,amt);
        this.UPIid = UPIid;
    }
    @Override
    void display(){
        System.out.println("Name of the payer: "+name);
        System.out.println("Transcation ID: "+transid);
        System.out.println("Amount to be pay :"+amt);
        System.out.println("Payment successful");  
    }

}
class netbanking extends payment{
    String bankname;
    netbanking( String name , int transid , int amt ,String bankname){
        super(name,transid,amt);
        this.bankname = bankname;
    }
    @Override
    void display(){
        System.out.println("Name of the payer: "+name);
        System.out.println("Transcation ID: "+transid);
        System.out.println("Selected bank for the payment: "+bankname);
        System.out.println("Amount to be pay :"+amt);
        System.out.println("Payment successful");  
    }

}
public class onlinepayment{
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter your name: ");
        String name = sc.next();
        System.out.println("Enter your transaction ID: ");
        int transid = sc.nextInt();
        System.out.println("Enter the amount: ");
        int amt = sc.nextInt();
        System.out.println("Selected the mode for the payment:\n 1.creditcard\n 2. UPI\n 3. Netbanking");
        int choice = sc.nextInt();
        if(choice ==1){
            System.out.println("Enter your credit card id: ");
            int creditid = sc.nextInt();
            creditcard c = new creditcard(name,transid,amt,creditid); 
            c.display();
        }
        else if (choice == 2){
            System.out.println("Enter your UPI id: ");
            int UPIid = sc.nextInt();
            UPI u = new UPI(name,transid,amt,UPIid);
            u.display();
        }
        else if (choice == 3){
             System.out.println("Enter the bank for payment: ");
            String bankname = sc.next();
            netbanking n = new netbanking (name,transid,amt,bankname);
            n.display();
        }
        else{
            System.out.println("Invalid choice");
        }
    }
}
