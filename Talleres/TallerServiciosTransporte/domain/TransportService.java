package domain;

/**
 * Abstract base class representing a passenger transport service.
 */
public abstract class TransportService {

    private int id;

    public TransportService(int id) {
        setId(id);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("Id must be greater than 0.");
        }
        this.id = id;
    }

    protected static void validateNonNegative(double value, String fieldName) {
        if (Double.isNaN(value) || Double.isInfinite(value) || value < 0) {
            throw new IllegalArgumentException(fieldName + " must be a non-negative finite number.");
        }
    }

    public abstract double calculateFare();

    @Override
    public String toString() {
        return "id=" + id + ", type=" + getClass().getSimpleName();
    }
}

