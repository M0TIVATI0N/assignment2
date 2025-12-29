public class Bus extends Vehicle implements Servicable {
    private int passengerCapacity;

    public Bus(String model, int year, double basePrice, int passengerCapacity) {
        super(model, year, basePrice);
        this.passengerCapacity = passengerCapacity;
    }

    @Override
    public double calculateInsuranceFee() {

        return (getBasePrice() * 0.10) + (passengerCapacity * 50);
    }

    @Override
    public void performService() {
        System.out.println("Checking the brake system and tire pressure");
    }

    @Override
    public int getServiceIntervalKm() {
        return 20000;
    }

    @Override
    public String toString() {
        return super.toString() + " places: " + passengerCapacity;
    }
}