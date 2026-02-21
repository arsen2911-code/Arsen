public class Main {

    public static void main(String[] args) {

        Vehicle car = new Car("Toyota", "Camry", 2020, 4, "Automatic");
        Vehicle bike = new Motorcycle("Yamaha", "R6", 2019, "Sport", false);

        Garage garage1 = new Garage();
        garage1.addVehicle(car);
        garage1.addVehicle(bike);

        Fleet fleet = new Fleet();
        fleet.addGarage(garage1);

        System.out.println("All vehicles in fleet:");
        fleet.findAllVehicles();

        System.out.println("\nStarting engines:");
        car.startEngine();
        bike.startEngine();

        System.out.println("\nStopping engines:");
        car.stopEngine();
        bike.stopEngine();
    }
}