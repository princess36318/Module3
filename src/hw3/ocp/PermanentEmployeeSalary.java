package hw3.ocp;

public class PermanentEmployeeSalary implements SalaryCalculator {
    @Override
    public double calculateSalary(Employee employee) {
        return employee.getBaseSalary() * 1.2; // 20% бонус
    }
}
