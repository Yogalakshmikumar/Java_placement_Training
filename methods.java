public class methods {
    static int mul(int a,int b){
        return a*b;

    }
    static double mul(double a, double b, double c){
        return a*b+c;
    }
    static int mul(int a, int b, int c){
        return a*b*c;
    }
    public static void main(String[] args){
        System.out.println(mul(90,78));
        System.out.println(mul(13.78,90.67,45.98));
        System.out.println(mul(3564,987,9824));
    }
    static void displayflowermenu(){
        System.out.println("**Welcome to the flower shop**");
        System.out.println("Choose the flower you want to buy");
        System.out.println("1.Lily-₹30\n2.Sunflower-₹50\n3.Jasmine-₹300\n4.Rose-₹10\n5.Lotus-₹60");
    }
    void displayprice(){
        System.out.println("1.30\n2.50\n3.300\n4.10\n5.60");
    }
    public static void main(String[] args){
        displayflowermenu();
        methods f1 = new methods();
        f1.displayprice();
    }
                                                             // pass by value //
    static void ages(int x){ // only copies will be passed , original value(40) doesn't changed
        x=60; 
        System.out.println("Inside the method: "+x);
    }
    public static void main(String[] args){
        int b=40;
        System.out.println("before calling: "+b);
        ages(b);
        System.out.println("After calling: "+b);
    }
                                                                // pass by value using object or reference //
    String name;
    static void changename(methods s){
        s.name = "xyz";  
    }
    public static void main(String[] args){
        methods s1= new methods();
        s1.name = "ABC";
        System.out.println("Before passing the reference :" +s1.name);
        changename(s1);
        System.out.println("After passing the reference: "+s1.name);
    }

}
