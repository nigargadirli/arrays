public class Vehicle {

        String brand;
        String model;
        String year;
        Integer price;
        String city;
        String mileage;

        Vehicle(String brand, String model, String year, int price, String city, String mileage) {
            this.brand = brand;
            this.model = model;
            this.year = year;
            this.price = price;
            this.city = city;
            this.mileage = this.mileage;
        }

    @Override
    public String toString() {
        return "Vehicle{" +
                "brand='" + brand + '\'' +
                ", model='" + model + '\'' +
                ", year='" + year + '\'' +
                ", price=" + price +
                ", city='" + city + '\'' +
                ", mileage='" + mileage + '\'' +
                '}';
    }
}
