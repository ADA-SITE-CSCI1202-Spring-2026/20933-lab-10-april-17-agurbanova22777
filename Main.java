import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

public class Main {
    public static void main(String[] args) {
        // Create and populate the list with various products
        List<Product> products = new ArrayList<>();
        products.add(new Product("Labubu", 1200.0, true));
        products.add(new Product("Chocolate", 3.99, true));
        products.add(new Product("Fidget toy", 5.5, false));
        products.add(new Product("Guitar", 950.0, true));
        products.add(new Product("Book", 9.99, true));
        products.add(new Product("Headphones", 189.99, true));
        products.add(new Product("Desk Lamp", 45.0, true));
        products.add(new Product("Necklace", 120.0, false));

        System.out.println("=== Original Product List ===");
        products.forEach(System.out::println);

        // Define the predicate using a single-statement lambda
        Predicate<Product> isAffordable = p -> p.getPrice() < 50 && p.isInStock();

        System.out.println("\n=== Removing items that are expensive or out of stock ===\n");

        // Use removeIf to remove items that don't meet the criteria
        products.removeIf(isAffordable.negate());

        System.out.println("=== Filtered Product List (Affordable & In Stock) ===");
        products.forEach(System.out::println);

        // ex. 2//
         System.out.println("\n\n===== EXERCISE 2: MAPPING =====\n");
        
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee("ALisa", "Aliyeva", 65000.0));
        employees.add(new Employee("Alsu", "Gurbanova", 75000.0));
        employees.add(new Employee("Boyukagha", "Gurbanov", 55000.0));
        employees.add(new Employee("Aziz", "Aliyev", 80000.0));
        employees.add(new Employee("Abbas", "Amirov", 62000.0));

        Function<Employee, String> formatCard = emp -> 
            "Name: [" + emp.getLastName() + ", " + emp.getFirstName() + "] - Salary: $" + emp.getSalary();

        Function<Employee, Double> salaryPicker = Employee::getSalary;

        System.out.println("Employee Information:\n");
        for (Employee emp : employees) {
            System.out.println(formatCard.apply(emp));
            System.out.println("Salary Value: $" + salaryPicker.apply(emp));
            System.out.println();
        }
    }
}
