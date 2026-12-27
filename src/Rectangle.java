public class Rectangle implements Shape{
    double height;
    double width;

    public Rectangle(double height, double width) {
        this.height = height;
        this.width = width;
    }

    @Override
    public double calculateArea() {
        return height*width;
    }

    @Override
    public double calculatePerim() {
        return 2*(height*width);
    }
}
