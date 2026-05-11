package bai4;

public class Rectangle {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    public double getArea() {
        return width * height;
    }

    public double getPerimeter() {
        return 2 * (width + height);
    }

    @Override
    public String toString() {
        return "Rectangle(width=" + width +
                ", height=" + height +
                ", area=" + getArea() +
                ", perimeter=" + getPerimeter() + ")";
    }

    public static void main(String[] args) {

        Rectangle r1 = new Rectangle(3, 4);
        Rectangle r2 = new Rectangle(5, 2);
        Rectangle r3 = new Rectangle(4.5, 3.5);

        System.out.println(r1);
        System.out.println(r2);
        System.out.println(r3);

        double maxArea = Math.max(r1.getArea(),
                Math.max(r2.getArea(), r3.getArea()));

        System.out.println("\nDien tich lon nhat: " + maxArea);

        int count = 0;

        if (r1.getArea() == maxArea) {
            System.out.println("Hinh co dien tich lon nhat: " + r1);
            count++;
        }

        if (r2.getArea() == maxArea) {
            System.out.println("Hinh co dien tich lon nhat: " + r2);
            count++;
        }

        if (r3.getArea() == maxArea) {
            System.out.println("Hinh co dien tich lon nhat: " + r3);
            count++;
        }

        if (count > 1) {
            System.out.println("Co nhieu hinh co cung dien tich lon nhat.");
        }
    }
}
