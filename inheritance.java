                                                                       // Inheritance //

/*class employee{
    int empID;
    String name ;
    int salary;
    String dept;
    void display(int empId,String name,int salary,String dept){
        System.out.println("Employee ID: "+empId);
        System.out.println("Employee name: "+name);
        System.out.println("Employee salary: "+salary);
        System.out.println("Department: "+dept);
    }
}
class developer extends employee{

}
class manager extends employee{

}
public class inheritance {
    /*public static void main(String[] args){
        employee e= new employee();
        developer d= new developer();
        manager m = new manager();
        e.display(301,"Priya",30000,"Finance");
        d.display(101,"Yoga",50000,"sales");
        m.display(102,"Yuva",60000,"HR");
    }
}/* */

                                                       // multi-level Inheritance //
/*class animal{
    void Animallive(){
    System.out.println("Animal lives both wild and domestic");
    }
}
class dog extends animal{
    void doglive(){
        System.out.println("Dog is a domestic animal");
    }
}
class tommy extends dog{
    void tommylive(){
        System.out.println("Tommy is a dog and a pet animal");
    }
}
public class inheritance{
    public static void main(String[] args){
        tommy t= new tommy();
        t.doglive();
        t.tommylive();
    }
}/* */

                                                              // hierarchical inheritance //

class flower{
    void smell(){
        System.out.println("Flower smell good");
    }
}
class lily extends flower{
    void colour(){
        System.out.println("Lily is in white colour");
    }
}
class lotus extends flower{
    void aquaticflower(){
        System.out.println("Lotus grows above the water");
    }
}
public class inheritance{
    public static void main(String[] args){
        lily li = new lily();
        lotus lo = new lotus();
        li.smell();
        li.colour();
        lo.smell();
        lo.aquaticflower();
    }
}
