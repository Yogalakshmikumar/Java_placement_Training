/*interface GPS{
    void navigate();
}
interface Musicplayer{
    void playmusic();
}
class car implements GPS,Musicplayer{
    public void navigate(){
        System.out.println("Car has the navigation system");
    }
    public void playmusic(){
        System.out.println("Car has the music player to play music");
    }
}

public class interfacetype {
   public static void main(String[] args){
    car c= new car();
    c.navigate();
    c.playmusic();
   } 
}/* */

                                                           // employee and student //

interface employee{
    void work();
}
interface student{
    void study();
}
class person implements employee,student{
    public void work(){
        System.out.println("The employee is working ");
    }
    public void study(){
        System.out.println("The student has been studying");
    }
}
public class interfacetype{
    public static void main(String[] args){
        person p = new person();
        p.work();
        p.study();
    }
}

