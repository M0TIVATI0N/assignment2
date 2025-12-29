public abstract class Vehicle {
    protected static int idGen = 1;
    private int id;
    private String model;
    private int year;
    private double basePrice;

    public Vehicle(String model, int year, double basePrice) {
        this.id = idGen++;
        setModel(model);
        setYear(year);
        setBasePrice(basePrice);
    }

    public int getId() { return id; }

    public String getModel() { return model; }
    public void setModel(String model) {
        if (model == null || model.trim().isEmpty()) {
            throw new IllegalArgumentException("The model is empty");
        }
        this.model = model;
    }

    public int getYear() { return year; }
    public void setYear(int year) {
        if (year < 1886 || year > 2026) {
            throw new IllegalArgumentException("Incorrect year of manufacture");
        }
        this.year = year;
    }

    public double getBasePrice() { return basePrice; }
    public void setBasePrice(double basePrice) {
        if (basePrice <= 0) {
            throw new IllegalArgumentException("The price must be greater than 0");
        }
        this.basePrice = basePrice;
    }

    public int getAge(int currentYear) {
        return currentYear - this.year;
    }

    public abstract double calculateInsuranceFee();

    @Override
    public String toString() {
        return String.format("ID: %d | %s (%d) | Base price: %.2f", id, model, year, basePrice);
    }
}