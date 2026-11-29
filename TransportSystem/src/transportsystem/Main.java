package transportsystem;

import transportsystem.models.Airplane;
import transportsystem.models.Boat;
import transportsystem.models.Bus;
import transportsystem.models.Taxi;
import transportsystem.models.TransportService;
import transportsystem.models.Train;
import transportsystem.services.TransportServiceManager;

public class Main {

    public static void main(String[] args) {
        TransportServiceManager manager = new TransportServiceManager();

        manager.addService(new Taxi(1, 5000, 2000, 10));
        manager.addService(new Bus(2, 3000, 25));
        manager.addService(new Train(3, 1500, 800, 120, 4));
        manager.addService(new Airplane(4, 250000, 8000, 20));
        manager.addService(new Boat(5, 30000, 1200, 50, 5000));

        System.out.println("=== All services ===");
        manager.displayAllServices();

        System.out.println("\n=== Find service with Id 3 ===");
        TransportService found = manager.findService(3);
        System.out.println(found != null ? found.getDetails() : "Service not found.");

        System.out.printf("%nTotal cost: $%.2f%n", manager.calculateTotalCost());
    }
}
