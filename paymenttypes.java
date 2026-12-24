import java.util.Scanner;
class payment{
    double amt;
    payment(double amt){
        this.amt = amt;
    }
    void processpayment(){

    }
}
class UPIPayment extends payment{
    UPIPayment(double amt){
        super(amt);
    }
    @Override
    void processpayment(){
        System.out.println("UPI Payment");
        System.out.println("Amount: "+amt);
        System.out.println("Payment completed using UPI");
    }

}
class creditcardpayment extends payment{
    creditcardpayment(double amt){
        super(amt);
    }
    @Override
    void processpayment(){                         
        System.out.println("Credit Card Payment");
        System.out.println("Amount: "+amt);
        System.out.println("Payment completed using Credit Card");
    }
}
class cashpayment extends payment{
    cashpayment(double amt){
        super(amt);
    }
    @Override
    void processpayment(){                   
        System.out.println("Cash Payment");
        System.out.println("Amount: "+amt);
        System.out.println("Payment completed using Cash");
    }
}
public class paymenttypes {
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);
        double upiamt = sc.nextDouble();
        double creditamt = sc.nextDouble();
        double cashamt = sc.nextDouble();
        payment upi = new UPIPayment(upiamt);
        payment credit = new creditcardpayment(creditamt);
        payment cash = new cashpayment(cashamt);
        upi.processpayment();
        credit.processpayment();
        cash.processpayment();
    }
}
