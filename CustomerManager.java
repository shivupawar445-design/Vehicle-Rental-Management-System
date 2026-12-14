import java.util.ArrayList;

public class CustomerManager {

    ArrayList<Customer> customers = new ArrayList<>();

    public void addCustomer(Customer customer) {
        customers.add(customer);
        System.out.println("Customer added successfully!");
    }

    public void displayCustomers() {

        if (customers.isEmpty()) {
            System.out.println("No customers registered.");
            return;
        }

        System.out.println("\n========== CUSTOMER LIST ==========");

        for (Customer customer : customers) {
            customer.displayCustomer();
        }
    }

    public Customer findCustomer(int id) {

        for (Customer customer : customers) {

            if (customer.customerId == id) {
                return customer;
            }
        }

        return null;
    }
}