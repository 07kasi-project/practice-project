package customerdiscountsystem;

@FunctionalInterface
public interface DiscountCalculator {
    double applyDiscount(Customer customer);
}

