package transportsystem.models;

public class Taxi extends TransportService {

    private double baseFare;
    private double costPerKilometer;
    private double distance;

    public Taxi(int serviceId, double baseFare, double costPerKilometer, double distance) {
        super(serviceId);
        this.baseFare = baseFare;
        this.costPerKilometer = costPerKilometer;
        this.distance = distance;
    }

    @Override
    public double calculateCost() {
        return baseFare + (costPerKilometer * distance);
    }

    @Override
    public String getDetails() {
        return String.format(
                "[Taxi #%d] Base fare: $%.2f, Cost/km: $%.2f, Distance: %.1f km, Total cost: $%.2f",
                serviceId, baseFare, costPerKilometer, distance, calculateCost());
    }
}
