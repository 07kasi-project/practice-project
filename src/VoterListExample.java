import java.util.HashSet;
import java.util.Set;

public class VoterListExample {
    //Think of a voter list – each voter must be unique.
    public static void main(String[] args) {
        Set<String> voters = new HashSet<>();
        voters.add("Kasi");
        voters.add("Ram");
        voters.add("Kasi"); // ignored silently

        for (String name : voters) {
            System.out.println(name); // unique values only
        }
    }
    //HashSet – no order
    //
    //LinkedHashSet – maintains insertion order
    //
    //TreeSet – sorted order
}
