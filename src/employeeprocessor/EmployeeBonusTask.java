package employeeprocessor;

public class EmployeeBonusTask implements Runnable {
    private Employee employee;

    public EmployeeBonusTask(Employee employee) {
        this.employee = employee;
    }

    @Override
    public void run() {
        double bonus = employee.getSalary() * 0.10; // 10% bonus
        System.out.println(Thread.currentThread().getName() + " → Bonus for " + employee.getName() + ": ₹" + bonus);
    }
}
