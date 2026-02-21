import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Scanner;

public class Main {
    private static  ArrayList<Product> products = new ArrayList<>();
    private static final String FILE_NAME = "products.csv";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean running = true;

        while(running){
            displayMenu();
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice){
                case 1:
                    System.out.println("1. Food");
                    System.out.println("2. Clothing");
                    System.out.println("3. Electronic");
                    System.out.println("Select product type(number) to add:");
                    int productType = sc.nextInt();
                    sc.nextLine();

                    if (productType == 1){
                        System.out.print("id: ");
                        String id = sc.nextLine();
                        System.out.print("name :");
                        String name = sc.nextLine();
                        System.out.print("price :");
                        double price = sc.nextDouble();
                        sc.nextLine();
                        System.out.print("stock :");
                        int stock = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Expiry Date :");
                        LocalDate expiryDate = LocalDate.parse(sc.nextLine());
                        System.out.print("Category: ");
                        String category = sc.nextLine();

                        Product p = new Food(id,name,price,stock,expiryDate,category);
                        addProduct(p);
                    } else if (productType == 2){
                        System.out.print("id: ");
                        String id = sc.nextLine();
                        System.out.print("name :");
                        String name = sc.nextLine();
                        System.out.print("price :");
                        double price = sc.nextDouble();
                        sc.nextLine();
                        System.out.print("stock :");
                        int stock = sc.nextInt();
                        sc.nextLine();
                        System.out.print("size :");
                        int Size = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Material: ");
                        String material = sc.nextLine();

                        Product p = new Clothing(id,name,price,stock,Size,material);
                        addProduct(p);
                    } else if (productType == 3) {
                        System.out.print("id: ");
                        String id = sc.nextLine();
                        System.out.print("name :");
                        String name = sc.nextLine();
                        System.out.print("price :");
                        double price = sc.nextDouble();
                        sc.nextLine();
                        System.out.print("stock :");
                        int stock = sc.nextInt();
                        sc.nextLine();
                        System.out.print("brand :");
                        String brand = sc.nextLine();
                        System.out.print("Warranty Months: ");
                        int warrantyMonths = sc.nextInt();

                        Product p = new Electronics(id,name,price,stock,brand,warrantyMonths);
                        addProduct(p);
                    }else{
                        System.out.println("Invalid Selection!");
                    }

                break;

                case 2:
                    viewAllProducts();
                    break;
                case 3:
                    viewAllProducts();
                    System.out.println("Which item are we selling? :");
                    int index = sc.nextInt() - 1;
                    sc.nextLine();

                    if(index >= 0 && index < products.size()){
                        Product p = products.get(index);
                        System.out.println("How many "+p.getName()+"are we selling? ");
                        int quantity = sc.nextInt();
                        sc.nextLine();
                        try {
                            p.sell(quantity);
                        } catch (InsufficientStockException e) {
                            throw new RuntimeException(e);
                        }
                    }
                    break;

                case 4:
                    viewAllProducts();
                    System.out.println("Which item are we restocking? :");
                    int indexR = sc.nextInt() - 1;
                    sc.nextLine();

                    if(indexR >= 0 && indexR < products.size()){
                        Product p = products.get(indexR);
                        System.out.println("How many "+p.getName()+"are we restocking? ");
                        int quantity = sc.nextInt();
                        sc.nextLine();
                        p.restock(quantity);
                    }
                    break;
                case 5:
                    checkExpired();
                    break;
                case 6:
                    searchProduct(sc);
                    break;
                case 7:
                    System.out.println("Logging out..");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid Selection!");

            }
        }

    }




    public static void addProduct(Product p){
       products.add(p);
       System.out.println(p.getName() + " added to inventory");
    }

    public static void searchProduct(Scanner sc){
        System.out.print("Search by name: ");
        String query = sc.nextLine().toLowerCase();

        System.out.println("\n=== Search Results ===");
        boolean found = false;
        for (Product product : products) {
            if (product.getName().toLowerCase().contains(query)) {
                System.out.println(product);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No products found.");
        }
    }

    public static void checkExpired(){
        for (Product product : products){
            if(Objects.equals(product.returnType(), "Food")){
                Food f = (Food) product;
                if(f.getExpiryDate().isBefore(LocalDate.now())){
                    System.out.println(f);
                }else{
                    System.out.print("No expired items in inventory!");
                }
            }
        }
    }
    public static void viewAllProducts(){
        if(products.isEmpty()){
            System.out.println("No products in stock!");
        }
        for (int i = 0; i<products.size();i++){
            System.out.println((i + 1) + ". " + products.get(i).getName()+", in stock :"+products.get(i).getStock());
        }
    }

    public static void displayMenu(){
        System.out.println("1. Add product");
        System.out.println("2. View all products");
        System.out.println("3. Sell product (decrease stock, handle exceptions)");
        System.out.println("4. Restock product");
        System.out.println("5. Check expired items (Food)");
        System.out.println("6. Search Products");
        System.out.println("7. Exit");
        System.out.print("choice :");
    }
}