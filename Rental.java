public class Rental {

    private String rentalId;
    private String customerId;
    private String vehicleId;
    private int numberOfDays;
    private double totalAmount;

    // Constructor
    public Rental(String rentalId, String customerId,
                  String vehicleId, int numberOfDays,
                  double totalAmount) {

        this.rentalId = rentalId;
        this.customerId = customerId;
        this.vehicleId = vehicleId;
        this.numberOfDays = numberOfDays;
        this.totalAmount = totalAmount;
    }

    // Getters
    public String getRentalId() {
        return rentalId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getVehicleId() {
        return vehicleId;
    }

    public int getNumberOfDays() {
        return numberOfDays;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    // Display Rental Details
    public void displayRental() {

        System.out.println("--------------------------------");
        System.out.println("Rental ID     : " + rentalId);
        System.out.println("Customer ID   : " + customerId);
        System.out.println("Vehicle ID    : " + vehicleId);
        System.out.println("Number of Days: " + numberOfDays);
        System.out.println("Total Amount  : ₹" + totalAmount);
        System.out.println("--------------------------------");
    }
}