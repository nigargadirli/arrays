public class Truck extends Vehicle {
    String loadCapacity;
    String axlecount;
    Truck(String brand, String model, String year, int price, String city, String mileage, String loadCapacity, String axlecount){
        super(brand, model, year, price, city, mileage);
        this.loadCapacity=loadCapacity;
        this.axlecount=axlecount;
    }

    @Override
    public String toString() {
        return "Truck{" +
                "loadCapacity='" + loadCapacity + '\'' +
                ", axlecount='" + axlecount + '\'' +
                '}';
    }
}
