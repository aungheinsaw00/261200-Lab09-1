package oop.ocp;

import org.w3c.dom.css.Rect;

public class Main {
    public static void main(String[] args) {
        Rectangle rectangle = new Rectangle(3 ,5);
        Circle circle = new Circle(2);
        Ellipse ellipse=new Ellipse(2,3);

        AreaCalculator ac = new AreaCalculator();
        System.out.println(ac.calculateArea(rectangle));
        System.out.println(ac.calculateArea(circle));
        System.out.println(ac.calculateArea(ellipse));


    }
    }
