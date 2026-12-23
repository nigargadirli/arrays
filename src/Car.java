 public class Car extends Vehicle{
        String doorCount;
        String fuelType;
        String transmission;
        Car(String brand, String model, String year, int price, String city, String mileage, String doorCount, String fuelType, String transmission) {
            super(brand,model,year,price,city,mileage);
            this.doorCount = doorCount;
            this.fuelType = fuelType;
            this.transmission = transmission;
        }

        @Override
        public String toString() {
            return "Car{" +
                    "doorCount='" + doorCount + '\'' +
                    ", fuelType='" + fuelType + '\'' +
                    ", transmission='" + transmission + '\'' +
                    '}';
        }
    }

