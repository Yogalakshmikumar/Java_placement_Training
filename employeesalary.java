class employee{
    String name;
    employee(String name){
        this.name = name;
    }
    void calculatesalary(){

    }
}
class fulltimeemployee extends employee{
    int basicsalary;
    int bonus;
    fulltimeemployee(String name,int basicsalary, int bonus){
        super(name);
        this.basicsalary = basicsalary;
        this.bonus = bonus;
    }

}
class parttimeemployee extends employee{
    int hoursworked;
    int hourlyrate;
    parttimeemployee(String name,int hoursworked, int hourlyrate){
        super(name);
        this.hoursworked = hoursworked;
        this.hourlyrate = hourlyrate;
    }

}


public class employeesalary {
    
}
