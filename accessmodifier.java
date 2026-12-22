class employee{
    private int salary =50000;
    int age=20;
    protected String dept = "ECE";
    public String name ="Yuva" ;
    public void  displayDetails(){
    System.out.println("Salary: "+salary);
    System.out.println("Name: "+name);
    System.out.println("Age: "+age);
    System.out.println("Dept: "+dept);
    }
}public class accessmodifier {
    public static void main(String[] args){
        employee e = new employee();
        e.displayDetails();
        System.out.println("Name: "+e.name);
        System.out.println("Age: "+e.age);
        System.out.println("Dept: "+e.dept); 
    }

}
