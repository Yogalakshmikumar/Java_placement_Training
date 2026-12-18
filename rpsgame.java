import java.util.Random;
import java.util.Scanner;
public class rpsgame {
    Scanner sc = new Scanner(System.in);
    int num;
    void computerchoice(int choice){
        Random r= new Random();
        int num  = r.nextInt(3)+1;
        display(choice,num);
    }
    void display(int choice,int num){
        System.out.println("Computer choice: "+num);
        checkwinner(choice,num);
    } 
    void startgame(){
        System.out.println("Welcome to rock paper scissors game!!! ");
        System.out.println("Enter your choice listed below(1-3): ");
        System.out.println("1.Rock");
        System.out.println("2.Paper");
        System.out.println("3.Scissors");
        int choice = sc.nextInt();
        computerchoice(choice);
    }
    void checkwinner(int choice,int num){
        if(num==choice){
            System.out.println("Match Draw!!");
        }
        else if(num==1 && choice ==2){
            System.out.println("you Win!!");
            System.out.println("Computer lose");
        }
        else if(num==2 && choice ==1){
            System.out.println("Computer win!!");
            System.out.println("You lose");
        }
        else if (num ==2 && choice ==3) {
            System.out.println("you Win!!");
            System.out.println("Computer lose");   
        }
         else if(num==3 && choice ==2){
            System.out.println("Computer win!!");
            System.out.println("You lose");
        }
         else if(num==3 && choice ==1){
            System.out.println("you Win!!");
            System.out.println("Computer lose");
        }
        else if(num==1 && choice ==3){
            System.out.println("Computer win!!");
            System.out.println("You lose");
        }
        else{
            System.out.println("Invalid");
        }
    }
    public static void main(String[] args){
        rpsgame g1 = new rpsgame();
        g1.startgame();
    }
}
