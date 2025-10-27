package openclose;

public class Circulo implements IFigure {
    private double radius;
    @Override
    public double area() {
        return radius * radius * Math.PI;
    }

    @Override
    public double perimeter() {
        return 2*Math.PI*radius;
    }
}
