package hw3.ocp;

public class ContractEmployeeSalary implements SalaryCalculator {
    @Override
    public double calculateSalary(Employee employee) {
        return employee.getBaseSalary() * 1.1; // 10% бонус
    }
}