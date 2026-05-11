import java.util.Scanner; // 

public class MainApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in); // 

        System.out.println("--- Simulasi Program Shape ---");
        System.out.print("Masukkan warna persegi panjang: ");
        String color = input.nextLine();

        System.out.print("Masukkan panjang: ");
        double length = input.nextDouble();

        System.out.print("Masukkan lebar: ");
        double width = input.nextDouble();

        // Membuat objek Rectangle [cite: 21]
        Rectangle rect = new Rectangle(color, length, width);

        System.out.println("\n--- Hasil Output ---");
        rect.displayInfo(); // Memanggil metode dari interface [cite: 20]

        input.close();
    }
}