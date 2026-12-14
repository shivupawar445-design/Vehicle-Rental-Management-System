import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        VehicleManager vehicleManager = new VehicleManager();
        CustomerManager customerManager = new CustomerManager();
        RentalManager rentalManager = new RentalManager();

        int choice;

        do {
            System.out.println("\n======================================");
            System.out.println("     VEHICLE RENTAL MANAGEMENT SYSTEM");
            System.out.println("======================================");
            System.out.println("1. Add Vehicle");
            System.out.println("2. Display Vehicles");
            System.out.println("3. Add Customer");
            System.out.println("4. Display Customers");
            System.out.println("5. Rent Vehicle");
            System.out.println("6. Return Vehicle");
            System.out.println("7. Display Rental Records");
            System.out.println("8. Exit");
            System.out.println("======================================");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Vehicle ID: ");
                    int vehicleId = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Vehicle Name: ");
                    String vehicleName = sc.nextLine();

                    System.out.print("Enter Vehicle Type: ");
                    String vehicleType = sc.nextLine();

                    System.out.print("Enter Rent Per Day: ");
                    double rent = sc.nextDouble();

                    Vehicle vehicle = new Vehicle(
                            vehicleId,
                            vehicleName,
                            vehicleType,
                            rent
                    );

                    vehicleManager.addVehicle(vehicle);
                    break;

                case 2:
                    vehicleManager.displayVehicles();
                    break;

                case 3:
                    System.out.print("Enter Customer ID: ");
                    int customerId = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Customer Name: ");
                    String customerName = sc.nextLine();

                    System.out.print("Enter Phone Number: ");
                    String phone = sc.nextLine();

                    Customer customer = new Customer(
                            customerId,
                            customerName,
                            phone
                    );

                    customerManager.addCustomer(customer);
                    break;

                case 4:
                    customerManager.displayCustomers();
                    break;

                case 5:
                    System.out.print("Enter Customer ID: ");
                    int rentCustomerId = sc.nextInt();

                    System.out.print("Enter Vehicle ID: ");
                    int rentVehicleId = sc.nextInt();

                    System.out.print("Enter Number of Days: ");
                    int days = sc.nextInt();

                    Customer rentCustomer =
                            customerManager.findCustomer(rentCustomerId);

                    Vehicle rentVehicle =
                            vehicleManager.findVehicle(rentVehicleId);

                    rentalManager.rentVehicle(
                            rentVehicle,
                            rentCustomer,
                            days
                    );
                    break;

                case 6:
                    System.out.print("Enter Vehicle ID: ");
                    int returnVehicleId = sc.nextInt();

                    Vehicle returnVehicle =
                            vehicleManager.findVehicle(returnVehicleId);

                    rentalManager.returnVehicle(returnVehicle);
                    break;

                case 7:
                    rentalManager.displayRentals();
                    break;

                case 8:
                    System.out.println(
                            "\nThank you for using Vehicle Rental Management System!"
                    );
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }

        } while (choice != 8);

        sc.close();
    }
}