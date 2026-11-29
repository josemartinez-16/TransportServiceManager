package transportsystem.models;

public class Train extends TransportService {

    private double costPerKilometer;
    private double fixedStationFee;
    private double distance;
    private int stationCount;

    public Train(int serviceId, double costPerKilometer, double fixedStationFee,
                 double distance, int stationCount) {
        super(serviceId);
        this.costPerKilometer = costPerKilometer;
        this.fixedStationFee = fixedStationFee;
        this.distance = distance;
        this.stationCount = stationCount;
    }

    @Override
    public double calculateCost() {
        return (costPerKilometer * distance) + (fixedStationFee * stationCount);
    }

    @Override
    public String getDetails() {
        return String.format(
                "[Train #%d] Cost/km: $%.2f, Station fee: $%.2f, Distance: %.1f km, Stations: %d, Total cost: $%.2f",
                serviceId, costPerKilometer, fixedStationFee, distance, stationCount, calculateCost());
    }
}
