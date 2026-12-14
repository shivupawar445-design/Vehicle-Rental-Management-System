import java.util.ArrayList;

public class VehicleManager {

    ArrayList<Vehicle> vehicles = new ArrayList<>();

    public void addVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
        System.out.println("Vehicle added successfully!");
    }

    public void displayVehicles() {

        if (vehicles.isEmpty()) {
            System.out.println("No vehicles available.");
            return;
        }

        System.out.println("\n========== VEHICLE LIST ==========");

        for (Vehicle vehicle : vehicles) {
            vehicle.displayVehicle();
        }
    }

    public Vehicle findVehicle(int id) {

        for (Vehicle vehicle : vehicles) {
            if (vehicle.vehicleId == id) {
                return vehicle;
            }
        }

        return null;
    }
}