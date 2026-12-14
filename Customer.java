public class Customer {

    int customerId;
    String customerName;
    String phone;

    public Customer(int customerId, String customerName, String phone) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.phone = phone;
    }

    public void displayCustomer() {
        System.out.println(
                "ID: " + customerId +
                " | Name: " + customerName +
                " | Phone: " + phone
        );
    }
}