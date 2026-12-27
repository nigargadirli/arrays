public interface Shape {
    double calculateArea();
    double calculatePerim();
    default void showInfo(){
        System.out.println("Area: " +calculateArea());
        System.out.println("Perimeter: " +calculatePerim());
    }
}
