import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static ArrayList<Product> products = new ArrayList<>();
    private static final String FILE_NAME = "products.csv";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean running = true;
    }

    public static void displayMenu(){
        System.out.println("1. Add product:");
        System.out.println("2. View all products");
        System.out.println("3. Sell product (decrease stock, handle exceptions)");
        System.out.println("4. Restock product");
        System.out.println("5. Restock");
        System.out.println("6. Check expired items (Food)");
        System.out.println("7. Search Products");
    }
}