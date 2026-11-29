package transportsystem.models;

public class Airplane extends TransportService {

    private double baseFare;
    private double costPerKilogram;
    private double luggageWeight;

    public Airplane(int serviceId, double baseFare, double costPerKilogram, double luggageWeight) {
        super(serviceId);
        this.baseFare = baseFare;
        this.costPerKilogram = costPerKilogram;
        this.luggageWeight = luggageWeight;
    }

    @Override
    public double calculateCost() {
        return baseFare + (costPerKilogram * luggageWeight);
    }

    @Override
    public String getDetails() {
        return String.format(
                "[Airplane #%d] Base fare: $%.2f, Cost/kg: $%.2f, Luggage: %.1f kg, Total cost: $%.2f",
                serviceId, baseFare, costPerKilogram, luggageWeight, calculateCost());
    }
}
