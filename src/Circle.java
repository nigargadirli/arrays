public class Circle implements Shape{
    double radius;
    public Circle(double radius){
        this.radius=radius;
    }

    @Override
    public double calculateArea() {
        return 3*radius*radius;
    }

    @Override
    public double calculatePerim() {
        return 2*3*radius;
    }
}
