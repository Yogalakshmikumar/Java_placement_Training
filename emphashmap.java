import java.util.*;

public class emphashmap {
    public static void main(String[] args) {

        HashMap<Integer, String> emp = new HashMap<>();

        // PUT
        emp.put(101, "Arun");
        emp.put(102, "Priya");
        emp.put(103, "Kavin");
        emp.put(104, "Divya");

        System.out.println("Employees: " + emp);

        // GET
        System.out.println("Get: " + emp.get(102));

        // REMOVE
        emp.remove(104);
        System.out.println("After Remove: " + emp);

        // CONTAINSKEY
        System.out.println("Contains Key: "
                + emp.containsKey(101));

        // CONTAINSVALUE
        System.out.println("Contains Value: "
                + emp.containsValue("Arun"));

        // KEYSET
        System.out.println("KeySet: " + emp.keySet());

        // ENTRYSET
        System.out.println("EntrySet: " + emp.entrySet());

        // PUTIFABSENT
        emp.putIfAbsent(105, "Ravi");
        System.out.println("PutIfAbsent: " + emp);

        // GETORDEFAULT
        System.out.println("GetOrDefault: "
                + emp.getOrDefault(106, "Not Found"));

        // REPLACE
        emp.replace(103, "Karthik");
        System.out.println("After Replace: " + emp);

        // SIZE
        System.out.println("Size: " + emp.size());

        // ISEMPTY
        System.out.println("IsEmpty: " + emp.isEmpty());

        // CLEAR
        emp.clear();
        System.out.println("After Clear: " + emp);

        System.out.println("IsEmpty after Clear: "
                + emp.isEmpty());
    }
}
