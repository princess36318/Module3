package hw3.ocp;

public class OcpMain {
    public static void main(String[] args) {
        Employee emp1 = new Employee("Alice", 1000);
        Employee emp2 = new Employee("Bob", 1200);
        Employee emp3 = new Employee("Charlie", 800);

        SalaryCalculator permanentCalc = new PermanentEmployeeSalary();
        SalaryCalculator contractCalc = new ContractEmployeeSalary();
        SalaryCalculator internCalc = new InternSalary();

        System.out.println("Permanent: " + permanentCalc.calculateSalary(emp1));
        System.out.println("Contract: " + contractCalc.calculateSalary(emp2));
        System.out.println("Intern: " + internCalc.calculateSalary(emp3));
    }
}