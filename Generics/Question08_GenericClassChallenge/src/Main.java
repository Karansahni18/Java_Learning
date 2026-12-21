public class Main {

    public static void main(String[] args) {

        // =========================
        // Employee Repository
        // =========================

        Repository<Employee> employeeRepository = new Repository<>();

        employeeRepository.add(
                new Employee("E101", "Karan", "IT")
        );

        employeeRepository.add(
                new Employee("E102", "Rahul", "HR")
        );

        employeeRepository.add(
                new Employee("E103", "Priya", "Finance")
        );

        System.out.println("All Employees:");

        for (Employee employee : employeeRepository.getAll()) {
            System.out.println(employee.getId());
        }

        System.out.println("\nFinding E102:");

        Employee employee = employeeRepository.findById("E102");

        if (employee != null) {
            System.out.println("Found: " + employee.getId());
        } else {
            System.out.println("Employee not found");
        }

        System.out.println("\nRemoving E102:");

        boolean employeeRemoved =
                employeeRepository.removeById("E102");

        System.out.println("Removed: " + employeeRemoved);

        System.out.println("\nEmployees after removal:");

        for (Employee emp : employeeRepository.getAll()) {
            System.out.println(emp.getId());
        }


        // =========================
        // Product Repository
        // =========================

        Repository<Product> productRepository = new Repository<>();

        productRepository.add(
                new Product("P101", "Laptop", 75000)
        );

        productRepository.add(
                new Product("P102", "Phone", 50000)
        );

        productRepository.add(
                new Product("P103", "Headphones", 5000)
        );

        System.out.println("\nAll Products:");

        for (Product product : productRepository.getAll()) {
            System.out.println(product.getId());
        }

        System.out.println("\nFinding P102:");

        Product product = productRepository.findById("P102");

        if (product != null) {
            System.out.println("Found: " + product.getId());
        } else {
            System.out.println("Product not found");
        }

        System.out.println("\nRemoving P102:");

        boolean productRemoved =
                productRepository.removeById("P102");

        System.out.println("Removed: " + productRemoved);

        System.out.println("\nProducts after removal:");

        for (Product p : productRepository.getAll()) {
            System.out.println(p.getId());
        }
    }
}