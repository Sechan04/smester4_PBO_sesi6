// Mengimplementasikan interface Actions [cite: 11, 20]
public abstract class Shape implements Actions {
    protected String color; // [cite: 15]

    public Shape(String color) { // [cite: 17]
        this.color = color;
    }

    // Metode abstrak yang wajib di-override oleh subclass [cite: 6, 18]
    public abstract double getArea(); 
}