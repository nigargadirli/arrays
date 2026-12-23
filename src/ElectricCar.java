public class ElectricCar extends Car {
        String batteryCapacity;
        String range;
    public ElectricCar(String brand, String model, String year, int price, String city, String mileage, String doorCount, String fuelType, String transmission, String batteryCapacity, String range) {
        super(brand, model, year, price, city, mileage, doorCount, fuelType, transmission);
        this.batteryCapacity = batteryCapacity;
        this.range = range;
    }

    @Override
    public String toString() {
        return "ElectricCar{" +
                "batteryCapacity='" + batteryCapacity + '\'' +
                ", range='" + range + '\'' +
                '}';
    }
}
