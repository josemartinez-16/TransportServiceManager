package transportsystem.services;

import java.util.ArrayList;
import java.util.List;

import transportsystem.models.TransportService;

public class TransportServiceManager {

    private List<TransportService> services = new ArrayList<>();

    public void addService(TransportService service) {
        if (service == null) {
            throw new IllegalArgumentException("Service cannot be null.");
        }
        services.add(service);
    }

    public void displayAllServices() {
        if (services.isEmpty()) {
            System.out.println("No services registered.");
            return;
        }

        for (TransportService service : services) {
            System.out.println(service.getDetails());
        }
    }

    public TransportService findService(int id) {
        for (TransportService service : services) {
            if (service.getServiceId() == id) {
                return service;
            }
        }
        return null;
    }

    public double calculateTotalCost() {
        double total = 0;
        for (TransportService service : services) {
            total += service.calculateCost();
        }
        return total;
    }
}
