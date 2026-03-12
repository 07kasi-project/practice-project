package examplesofjavaeight;

import java.util.Arrays;
import java.util.List;

public class MethodConstructorReferences {
    public static void main(String[] args) {

        //ClassName::methodName
        // object::instanceMethod
        //ClassName::new // constructor reference
        // Example of a method reference to a static method
        List<String> names = Arrays.asList("Kasi", "Ram");
        names.forEach(System.out::println); // instead of lambda

    }
}
