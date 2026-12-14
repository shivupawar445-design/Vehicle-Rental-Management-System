public class Vehicle {

    int vehicleId;
    String vehicleName;
    String vehicleType;
    double rentPerDay;
    boolean available;

    public Vehicle(int vehicleId, String vehicleName, String vehicleType, double rentPerDay) {
        this.vehicleId = vehicleId;
        this.vehicleName = vehicleName;
        this.vehicleType = vehicleType;
        this.rentPerDay = rentPerDay;
        this.available = true;
    }

    public void displayVehicle() {
        System.out.println(
            "ID: " + vehicleId +
            " | Name: " + vehicleName +
            " | Type: " + vehicleType +
            " | Rent/Day: ₹" + rentPerDay +
            " | Status: " + (available ? "Available" : "Rented")
        );
    }
}