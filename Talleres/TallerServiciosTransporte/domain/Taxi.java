package domain;

/**
 * Represents a taxi transport service charged by base fare plus distance traveled.
 */
public class Taxi extends TransportService {

    private double baseFare;
    private double pricePerKm;
    private double distanceKm;

    public Taxi(int id, double baseFare, double pricePerKm, double distanceKm) {
        super(id);
        setBaseFare(baseFare);
        setPricePerKm(pricePerKm);
        setDistanceKm(distanceKm);
    }

    public double getBaseFare() {
        return baseFare;
    }

    public void setBaseFare(double baseFare) {
        validateNonNegative(baseFare, "Base fare");
        this.baseFare = baseFare;
    }

    public double getPricePerKm() {
        return pricePerKm;
    }

    public void setPricePerKm(double pricePerKm) {
        validateNonNegative(pricePerKm, "Price per km");
        this.pricePerKm = pricePerKm;
    }

    public double getDistanceKm() {
        return distanceKm;
    }

    public void setDistanceKm(double distanceKm) {
        validateNonNegative(distanceKm, "Distance (km)");
        this.distanceKm = distanceKm;
    }

    @Override
    public double calculateFare() {
        return baseFare + pricePerKm * distanceKm;
    }

    @Override
    public String toString() {
        return super.toString()
                + ", baseFare=" + baseFare
                + ", pricePerKm=" + pricePerKm
                + ", distanceKm=" + distanceKm;
    }
}

