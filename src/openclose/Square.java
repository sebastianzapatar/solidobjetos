package openclose;

import java.awt.*;

public class Square implements IFigure {
    private double h;
    public Square(double h) {
        this.h=h;
    }
    @Override
    public double area() {
        return h*h;
    }

    @Override
    public double perimeter() {
        return 4*h;
    }
}
