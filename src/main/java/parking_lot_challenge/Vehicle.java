package parking_lot_challenge;

public class Vehicle {
    private String plateNumber;
    private VehicleType type;
    //pojo constructor
    public Vehicle(String plateNumber, VehicleType type) {
        this.plateNumber = plateNumber;
        this.type = type;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public VehicleType getType() {
        return type;
    }

    @Override
    public String toString() {
        return type + " [" + plateNumber + "]";
    }
}
