import java.util.ArrayList;
import java.util.List;

class Company {
    private List<Employee> employees;

    Company(){
        employees = new ArrayList<>();
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public  void add(Employee employee) {
        employees.add(employee);
    }
}

class Employee {
    private static int lastEmployeeId = 0;
    private int id;
    private String name;
    private double salary;

    Employee(String name, double salary){
        this.id = ++lastEmployeeId;
        this.name = name;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", salary=" + salary +
                '}';
    }
}

public class Assignment3 {
    public static void main(String[] args) {
        Employee emp1 = new Employee("emp1", 1000);
        Employee emp2 = new Employee("emp2", 2000);
        Employee emp3 = new Employee("emp3", 3000);

        Company comp1 = new Company();
        comp1.add(emp1);
        comp1.add(emp2);
        comp1.add(emp3);

        List<Employee> emps = comp1.getEmployees();
        for(Employee emp: emps){
            System.out.println(emp);
        }
    }
}
