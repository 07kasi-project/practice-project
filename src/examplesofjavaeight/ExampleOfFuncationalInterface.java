package examplesofjavaeight;

public class ExampleOfFuncationalInterface {
    public static void main(String[] args) {
        // Example of a functional interface using a lambda expression
        @FunctionalInterface
        interface Greeter {
            void greet(String name);
        }

        Greeter hello = (name) -> System.out.println("Hello, " + name);
        hello.greet("Kasi");
    }
}
