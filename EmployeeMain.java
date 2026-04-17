import java.util.*;
import java.util.function.Function;

class Employee {
    String firstName;
    String lastName;
    double salary;

    Employee(String firstName, String lastName, double salary) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.salary = salary;
    }

    String getFirstName() {
        return firstName;
    }

    String getLastName() {
        return lastName;
    }

    double getSalary() {
        return salary;
    }
}

public class EmployeeMain {
    public static void main(String[] args) {
        List<Employee> list = new ArrayList<>();

        list.add(new Employee("Lady", "Gaga", 5000));
        list.add(new Employee("Brad", "Pitt", 4500));

        Function<Employee, String> formatCard =
            e -> "Name: [" + e.getLastName() + ", " + e.getFirstName() + "] - Salary: $" + e.getSalary();

        Function<Employee, Double> salaryPicker =
            Employee::getSalary;

        for (Employee e : list) {
            System.out.println(formatCard.apply(e));
            System.out.println("Salary only: " + salaryPicker.apply(e));
        }
    }
}