package oop.ocp;

public class Circle extends Shape {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;


    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public double getRadius() {
        return this.radius;
    }

    @Override
    public double calculateArea() {
        return Math.PI * this.radius * this.radius;
    }

}
