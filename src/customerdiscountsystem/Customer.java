package customerdiscountsystem;

public class Customer {
    private String name;
    private int age;
    private double purchaseAmount;

    public Customer(String name, int age, double purchaseAmount) {
        this.name = name;
        this.age = age;
        this.purchaseAmount = purchaseAmount;
    }

    public String getName() { return name; }
    public int getAge() { return age; }
    public double getPurchaseAmount() { return purchaseAmount; }

    @Override
    public String toString() {
        return "Customer{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", purchaseAmount=" + purchaseAmount +
                '}';
    }
}

