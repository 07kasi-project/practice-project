import java.util.HashMap;
import java.util.Map;

public class MapExample {
    //Think of it as a Student ID Card system:
    //Each student has a unique ID → mapped to their name.
    public static void main(String[] args) {
        Map<Integer, String> studentMap = new HashMap<>();
        studentMap.put(101, "Kasi");
        studentMap.put(102, "Ram");
        studentMap.put(103, "Kasi");

        System.out.println("Student with ID 102: " + studentMap.get(102));

        for (Map.Entry<Integer, String> entry : studentMap.entrySet()) {
            System.out.println("ID: " + entry.getKey() + ", Name: " + entry.getValue());
        }
    }
    //HashMap – no order
    //
    //LinkedHashMap – maintains insertion order
    //
    //TreeMap – sorted by key
}
