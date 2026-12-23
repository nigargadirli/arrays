 public class Motorcycle extends Vehicle {
        String engineVolume;
        Boolean hasBox;
        Motorcycle(String brand, String model, String year, int price, String city, String mileage, String engineVolume, boolean hasBox){
            super(brand, model, year, price, city, mileage);
            this.engineVolume=engineVolume;
            this.hasBox=hasBox;
        }

        @Override
        public String toString() {
            return "Motorcycle{" +
                    "engineVolume='" + engineVolume + '\'' +
                    ", hasBox=" + hasBox +
                    '}';
        }
    }


