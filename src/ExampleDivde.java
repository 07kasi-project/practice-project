public class ExampleDivde {

    public static void main(String[] args) {
        // Example of division
        int numerator = 10;
        int denominator = 2;
//Throw IllegalArgumentException if b == 0
        if (denominator == 0) {
            throw new IllegalArgumentException("Denominator cannot be zero.");
        }

        int result = numerator / denominator;
        System.out.println("Result of division: " + result);
    }


}
