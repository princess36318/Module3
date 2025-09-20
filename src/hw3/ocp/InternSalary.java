package hw3.ocp;

public class InternSalary implements SalaryCalculator {
    @Override
    public double calculateSalary(Employee employee) {
        return employee.getBaseSalary() * 0.8; // 80% зарплаты
    }
}