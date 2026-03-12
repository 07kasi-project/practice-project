package examplesofjavaeight;

import java.util.Optional;

public class OptionalExample {
    public static void main(String[] args) {
        // Example of using Optional to avoid NullPointerException
        Optional<String> name = Optional.ofNullable(getName());
        name.ifPresent(System.out::println);
    }

    private static String getName() {
        return "John Doe"; // Example return value
    }
}
// Benefits:
// Avoid NullPointerException
//
// Use map, orElse, orElseGet, filter, flatMap