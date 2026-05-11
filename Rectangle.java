public class Rectangle extends Shape {
    private double length; // [cite: 13]
    private double width;  // [cite: 14]

    public Rectangle(String color, double length, double width) {
        super(color); // Memanggil constructor abstract class [cite: 17]
        this.length = length;
        this.width = width;
    }

    @Override
    public double getArea() { // Implementasi rumus luas [cite: 18, 19]
        return length * width;
    }

    @Override
    public void displayInfo() { // Implementasi dari interface Actions [cite: 20]
        System.out.println("Shape: Rectangle");
        System.out.println("Color: " + color);
        System.out.println("Area : " + getArea());
    }
}