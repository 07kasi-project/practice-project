import java.util.HashMap;
import java.util.Map;

public class ExamplesOfMap {

    public static void main(String args[]) {
        // create a map and store Empoyee id  and thier names
        Map<Integer, String> employeeMap = new HashMap<>();
        employeeMap.put(101, "John Doe");
        employeeMap.put(102, "Jane Smith");
        employeeMap.put(103, "Alice Johnson");
        employeeMap.put(104, "Bob Brown");
        employeeMap.put(105, "Charlie White");

        for(Map.Entry<Integer, String> entry : employeeMap.entrySet()) {
            // print the key and value of each entry
            System.out.println("Employee ID: " + entry.getKey() + ", Name: " + entry.getValue());
        }
    }
}
