import java.util.ArrayList;
import java.util.List;

public class ListExample {
    // Think of it like a classroom attendance list – students come in order, and the same name can appear more than once.
    public static void main(String[] args) {
        List<String> students = new ArrayList<>();
        students.add("Kasi");
        students.add("Ram");
        students.add("Kasi"); // duplicate allowed

        System.out.println("Total Students: " + students.size());
        for (String s : students) {
            System.out.println(s);
        }
    }
}
