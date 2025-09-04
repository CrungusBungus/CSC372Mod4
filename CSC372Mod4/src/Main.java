abstract class Shape {
    abstract double area();
    abstract double perimeter();
    abstract void tostring();
}

class Rectangle extends Shape {
    double width;
    double length;

    // Overwriting the abstract methods
    double area() {
        return width * length;
    }
    double perimeter() {
        return width * 2 + length * 2;
    }

    // Constructor
    public Rectangle(double w, double l) {
        this.width = w;
        this.length = l;
    }

    // Area & Perimeter
    public void tostring() {
        System.out.println("- Rectangles's data -");
        System.out.println("Area: " + area());
        System.out.println("Perimeter: " + perimeter());
    }
}

class Circle extends Shape {
    double radius;

    // Overwriting the abstract methods
    double area() {
        // πR^2
        return Math.PI * Math.pow(radius, 2);
    }
    double perimeter() {
        // 2πr
        return 2 * Math.PI * radius;
    }

    // Constructor
    public Circle(double r) {
        this.radius = r;
    }

    // Area & Perimeter
    public void tostring() {
        System.out.println("- Circle's data -");
        System.out.println("Area: " + area());
        System.out.println("Perimeter: " + perimeter());
    }
}

class Triangle extends Shape {
    double side1;
    double side2;
    double side3;

    // Overwriting the abstract methods
    double area() {
        // Semiperimeter for Heron's formula
        double s = perimeter() / 2;
        // Heron's formula to find the area using only sides
        return Math.sqrt(s*(s-side1)*(s-side2)*(s-side3));
    }
    double perimeter() {
        return side1 + side2 + side3;
    }

    // Constructor
    public Triangle(double s1, double s2, double s3) {
        this.side1 = s1;
        this.side2 = s2;
        this.side3 = s3;
    }

    // Area & Perimeter
    public void tostring() {
        System.out.println("- Triangle's data -");
        System.out.println("Area: " + area());
        System.out.println("Perimeter: " + perimeter());
    }
}

public class Main {
    public static void main(String[] args) {
        Rectangle rec = new Rectangle(5,10);
        Circle cir = new Circle(6);
        Triangle tri = new Triangle(8,4,10);
        Shape[] shapes = {rec,cir,tri};
        for (Shape sh : shapes) {
            sh.tostring();
        }
    }
}