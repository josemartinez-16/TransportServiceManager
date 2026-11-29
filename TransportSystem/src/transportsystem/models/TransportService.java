package transportsystem.models;

public abstract class TransportService {

    protected int serviceId;

    protected TransportService(int serviceId) {
        this.serviceId = serviceId;
    }

    // Public getter so the manager (different package) can look services up by id
    public int getServiceId() {
        return serviceId;
    }

    public abstract double calculateCost();

    public abstract String getDetails();
}
