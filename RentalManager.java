import java.util.ArrayList;

public class RentalManager {

    ArrayList<String> rentals = new ArrayList<>();

    public void rentVehicle(
            Vehicle vehicle,
            Customer customer,
            int days) {

        if (vehicle == null) {
            System.out.println("Vehicle not found!");
            return;
        }

        if (customer == null) {
            System.out.println("Customer not found!");
            return;
        }

        if (!vehicle.available) {
            System.out.println("Vehicle is already rented!");
            return;
        }

        double total = vehicle.rentPerDay * days;

        vehicle.available = false;

        String record =
            "Customer: " + customer.customerName +
            " | Vehicle: " + vehicle.vehicleName +
            " | Days: " + days +
            " | Total Rent: ₹" + total;

        rentals.add(record);

        System.out.println("\nVehicle rented successfully!");
        System.out.println("Total Rent: ₹" + total);
    }

    public void returnVehicle(Vehicle vehicle) {

        if (vehicle == null) {
            System.out.println("Vehicle not found!");
            return;
        }

        if (vehicle.available) {
            System.out.println("Vehicle is already available!");
            return;
        }

        vehicle.available = true;

        System.out.println("Vehicle returned successfully!");
    }

    public void displayRentals() {

        if (rentals.isEmpty()) {
            System.out.println("No rental records found.");
            return;
        }

        System.out.println("\n========== RENTAL RECORDS ==========");

        for (String rental : rentals) {
            System.out.println(rental);
        }
    }
}