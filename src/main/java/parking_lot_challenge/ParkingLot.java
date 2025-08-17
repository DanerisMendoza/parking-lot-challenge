package parking_lot_challenge;
import java.util.ArrayList;
import java.util.List;

public class ParkingLot {
    private int capacity;
    private List<Vehicle> parkedVehicles;

    public ParkingLot(int capacity) {
        this.capacity = capacity;
        this.parkedVehicles = new ArrayList<>();
    }

    public boolean parkVehicle(Vehicle vehicle) {
        if (parkedVehicles.size() >= capacity) {
            System.out.println("Parking lot full! Cannot park " + vehicle);
            return false;
        }
        parkedVehicles.add(vehicle);
        System.out.println(vehicle + " parked.");
        return true;
    }

    public boolean removeVehicle(String plateNumber) {
        for (Vehicle v : parkedVehicles) {
            if (v.getPlateNumber().equalsIgnoreCase(plateNumber)) {
                parkedVehicles.remove(v);
                System.out.println(v + " removed.");
                return true;
            }
        }
        System.out.println("Vehicle with plate " + plateNumber + " not found.");
        return false;
    }

    public void displayParkedVehicles() {
        if (parkedVehicles.isEmpty()) {
            System.out.println("No vehicles parked.");
        } else {
            System.out.println("Vehicles currently parked:");
            for (Vehicle v : parkedVehicles) {
                System.out.println(" - " + v);
            }
        }
    }
}

