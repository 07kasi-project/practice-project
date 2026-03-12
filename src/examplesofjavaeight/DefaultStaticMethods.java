package examplesofjavaeight;

public class DefaultStaticMethods {
    public static void main(String[] args) {
        // Example of a default method in an interface
        MyInterface myInterface = new MyInterface() {};
        myInterface.show(); // Calls the default method

        // Example of a static method in an interface
        MyInterface.print(); // Calls the static method
    }
    interface MyInterface {
        default void show() {
            System.out.println("Default method");
        }

        static void print() {
            System.out.println("Static method");
        }
    }

}
