package transportsystem.models;

public class Boat extends TransportService {

    private double baseFare;
    private double costPerKilometer;
    private double distance;
    private double boardingFee;

    public Boat(int serviceId, double baseFare, double costPerKilometer,
                double distance, double boardingFee) {
        super(serviceId);
        this.baseFare = baseFare;
        this.costPerKilometer = costPerKilometer;
        this.distance = distance;
        this.boardingFee = boardingFee;
    }

    @Override
    public double calculateCost() {
        return baseFare + (costPerKilometer * distance) + boardingFee;
    }

    @Override
    public String getDetails() {
        return String.format(
                "[Boat #%d] Base fare: $%.2f, Cost/km: $%.2f, Distance: %.1f km, Boarding fee: $%.2f, Total cost: $%.2f",
                serviceId, baseFare, costPerKilometer, distance, boardingFee, calculateCost());
    }
}
