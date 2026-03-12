package examplesofjavaeight;

import java.util.Arrays;
import java.util.List;

public class ExamplesOfLambdas {
    public static void main(String[] args) {
        //(parameter) -> expression_or_block
        // Example of a lambda expression that prints a message
        List<String> names =  Arrays.asList("Kasi","ram","Ajay","siri","kasi");
        names.sort((a,b) -> a.compareTo(b));
        System.out.println("Sorted names: " + names);
        List<String> names1 =  Arrays.asList("Kasi","ram","Ajay","siri","kasi");
        names.sort(String::compareTo);
        System.out.println("Sorted names using method reference: " + names1);
    }
}
