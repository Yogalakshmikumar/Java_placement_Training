import java.util.Scanner;
class vehicle{
    String brand;
    int speed;
    vehicle(String brand, int speed){
        this.brand = brand;
        this.speed = speed;

    }
    void displaydetails(){
        System.out.println("Brand: "+brand);
        System.out.println("Speed: "+speed);

    }

}
class car extends vehicle{
    int no_of_doors;
    car(String brand, int speed,int no_of_doors){
        super(brand,speed);
        this.no_of_doors = no_of_doors;
    }
    void displaydetails(){
        System.out.println("Car details: ");
        super.displaydetails();
        System.out.println("NumberOfDoors: "+no_of_doors);
    }

}
class bike extends vehicle{
    String biketype;
    bike(String brand,int speed,String biketype){
        super(brand,speed);
        this.biketype = biketype;
    }
    void displaydetails(){
        System.out.println("Bike details: ");
        super.displaydetails();
        System.out.println("Bike Type: "+biketype);
    }
}


public class vehicledetails {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String carbrand = sc.nextLine();
        int carspeed = sc.nextInt();
        int doors = sc.nextInt();
        car c =new car(carbrand,carspeed,doors);
        

    }
}
