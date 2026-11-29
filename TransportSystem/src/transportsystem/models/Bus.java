package transportsystem.models;

public class Bus extends TransportService {

    private double pricePerPassenger;
    private int passengerCount;

    public Bus(int serviceId, double pricePerPassenger, int passengerCount) {
        super(serviceId);
        this.pricePerPassenger = pricePerPassenger;
        this.passengerCount = passengerCount;
    }

    @Override
    public double calculateCost() {
        return pricePerPassenger * passengerCount;
    }

    @Override
    public String getDetails() {
        return String.format(
                "[Bus #%d] Price/passenger: $%.2f, Passengers: %d, Total cost: $%.2f",
                serviceId, pricePerPassenger, passengerCount, calculateCost());
    }
}
