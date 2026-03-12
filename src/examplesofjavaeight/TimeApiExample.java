package examplesofjavaeight;

public class TimeApiExample {
    public static void main(String[] args) {
        // Example of using the new Date and Time API in Java 8
        java.time.LocalDate today = java.time.LocalDate.now();
        java.time.LocalTime now = java.time.LocalTime.now();
        java.time.LocalDateTime dateTime = java.time.LocalDateTime.now();

        System.out.println("Today's date: " + today);
        System.out.println("Current time: " + now);
        System.out.println("Current date and time: " + dateTime);
    }
}
