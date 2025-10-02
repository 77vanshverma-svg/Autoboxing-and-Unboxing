import java.util.*;
import static java.util.stream.Collectors.*;

class Employee {
    String name;
    int age;
    double salary;
    double marks;       // can be student marks or performance score
    String department;  // can serve as category

    Employee(String name, int age, double salary, double marks, String department) {
        this.name = name;
        this.age = age;
        this.salary = salary;
        this.marks = marks;
        this.department = department;
    }

    @Override
    public String toString() {
        return name + " (Age: " + age + ", Salary: " + salary 
               + ", Marks: " + marks + ", Dept: " + department + ")";
    }
}

public class UnifiedEmployeeDemo {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
            new Employee("Alice", 30, 60000, 80, "HR"),
            new Employee("Bob", 25, 50000, 65, "Finance"),
            new Employee("Charlie", 35, 70000, 90, "Finance"),
            new Employee("David", 28, 55000, 72, "HR"),
            new Employee("Ella", 32, 75000, 88, "IT"),
            new Employee("Frank", 29, 40000, 60, "IT")
        );

        // -------- Part A: Sorting Employees (Lambda) --------
        System.out.println("\n--- Part A: Sorting Employees ---");
        System.out.println("Original List:");
        employees.forEach(System.out::println);

        employees.sort((e1, e2) -> e1.name.compareTo(e2.name));
        System.out.println("\nSorted by Name:");
        employees.forEach(System.out::println);

        employees.sort((e1, e2) -> Integer.compare(e1.age, e2.age));
        System.out.println("\nSorted by Age:");
        employees.forEach(System.out::println);

        employees.sort((e1, e2) -> Double.compare(e2.salary, e1.salary));
        System.out.println("\nSorted by Salary (Descending):");
        employees.forEach(System.out::println);

        // -------- Part B: Filtering by Marks (Streams) --------
        System.out.println("\n--- Part B: Filtering High-Scoring Employees (Marks > 75) ---");
        employees.stream()
                 .filter(e -> e.marks > 75)
                 .sorted((e1, e2) -> Double.compare(e2.marks, e1.marks)) // descending marks
                 .map(e -> e.name + " (" + e.marks + "%)")
                 .forEach(System.out::println);

        // -------- Part C: Grouping by Department (Streams) --------
        System.out.println("\n--- Part C: Department Analytics ---");
        // Group employees by department
        Map<String, List<Employee>> grouped = employees.stream()
                .collect(groupingBy(e -> e.department));
        System.out.println("Employees Grouped by Department:");
        grouped.forEach((d, list) -> System.out.println(d + " -> " + list));

        // Find highest salary employee in each department
        Map<String, Optional<Employee>> maxSalary = employees.stream()
                .collect(groupingBy(e -> e.department,
                        maxBy(Comparator.comparingDouble(e -> e.salary))));
        System.out.println("\nHighest Salary in Each Department:");
        maxSalary.forEach((d, emp) -> System.out.println(d + " -> " + emp.orElse(null)));

        // Average salary across all departments
        double avgSalary = employees.stream()
                .collect(averagingDouble(e -> e.salary));
        System.out.println("\nAverage Salary of All Employees: " + avgSalary);
    }
}
