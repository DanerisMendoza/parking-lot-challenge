package parking_lot_challenge;

public class ParkingLotChallengeApplication {

	public static void main(String[] args) {
        System.out.println("-----\n");
        ParkingLot lot = new ParkingLot(3);
                
        lot.displayParkedVehicles();
        Vehicle car1 = new Vehicle("ABC-123", VehicleType.CAR);
        Vehicle bike1 = new Vehicle("MOTO-777", VehicleType.BIKE);
        Vehicle truck1 = new Vehicle("TRK-999", VehicleType.TRUCK);
        Vehicle car2 = new Vehicle("XYZ-321", VehicleType.CAR);
		
        lot.parkVehicle(car1);
        lot.parkVehicle(bike1);
        lot.parkVehicle(truck1);

        lot.displayParkedVehicles();

        // Try to add when full
        lot.parkVehicle(car2);

        // Remove vehicle
        lot.removeVehicle("MOTO-777");

        lot.displayParkedVehicles();
	}

}
