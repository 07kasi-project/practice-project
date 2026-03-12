package customerdiscountsystem;

import java.util.*;

public class CustomerApp {
    public static void main(String[] args) {
        List<Customer> customers = Arrays.asList(
                new Customer("Kasi", 30, 1200.0),
                new Customer("Ram", 65, 2000.0),
                null // Simulate a null customer
        );

        // Lambda for senior citizen discount (age > 60 → 20% discount)
        DiscountCalculator seniorDiscount = (cust) -> {
            if (cust.getAge() > 60) return cust.getPurchaseAmount() * 0.20;
            else return 0.0;
        };

        for (Customer customer : customers) {
           Optional.ofNullable(customer).ifPresentOrElse(
                   (cust) -> {
                       double discount = seniorDiscount.applyDiscount(cust);
                       System.out.println("Customer: " + cust.getName() +
                               " | Discount: ₹" + discount);
                   },
                   () -> System.out.println("Customer is null, skipping discount calculation.")
           );
        }
    }
}
