import java.util.ArrayList;
import java.util.List;

abstract class Employee {
    protected String name;
    protected double baseSalary;

    public Employee(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }
    public String getName() {
        return name;
    }
    public abstract double calculateSalary();
}
interface BonusCalculator {
    double getBonus();
}
class OfficeStaff extends Employee {
    public OfficeStaff(String name, double baseSalary) {
        super(name, baseSalary);
    }
    @Override
    public double calculateSalary() {
        return baseSalary;
    }
}
class Manager extends Employee implements BonusCalculator {
    private double kpiBonus;
    public Manager(String name, double baseSalary, double kpiBonus) {
        super(name, baseSalary);
        this.kpiBonus = kpiBonus;
    }
    @Override
    public double getBonus() {
        return kpiBonus;
    }
    @Override
    public double calculateSalary() {
        return baseSalary + getBonus();
    }
}
public class ss10_5 {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new OfficeStaff("An", 8000));
        employees.add(new Manager("Bình", 15000, 5000));
        System.out.println("Lương nhân viên:");
        for(Employee employee : employees) {
            System.out.println("Tên: " + employee.getName());
            System.out.println("Lương cơ bản: " + employee.baseSalary);

            if(employee instanceof BonusCalculator) {
                BonusCalculator bonus = (BonusCalculator) employee;
                System.out.println("Thường kpi: " + bonus.getBonus());
            } else System.out.println("Không có thưởng kpi");
            System.out.println("Tổng lương: " + employee.calculateSalary());
            System.out.println("-------------------------");
        }
    }
}