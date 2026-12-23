import java.util.Scanner;
class banking{
    private double balance;
    public double deposit(double amount){
        balance+=amount;
        return balance;
    }
    public void withdraw(double amount){
         if(amount>0 && amount<=balance){
            balance-=amount;
            System.out.printf("\nBalance after withdraw: %.2f",balance);
        }
        else{
           System.out.println("Insufficient funds"); 
        }
    }
    public double getbalance(){
        return balance;
    }
    public void setbalance(double balance){
        this.balance=balance;
    }
}
public class bank {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        double balance = sc.nextFloat();
        double depositamt = sc.nextFloat();
        double withdrawamt = sc.nextFloat();
        banking d= new banking();
        d.setbalance(balance);
        d.deposit(depositamt);
        System.out.printf("Balance after deposit: %.2f",d.getbalance());
        d.withdraw(withdrawamt);
       


        

    }
    
}
